package com.jdc.mkt.test.criteria;

import org.junit.jupiter.api.Test;

import com.jdc.mkt.test.util.JpaFactory;
import com.jdc.query.Category_;
import com.jdc.query.Product;
import com.jdc.query.Product_;
import com.jdc.query.VoucherDetail;
import com.jdc.query.VoucherDetail_;
import com.jdc.query.Voucher_;

public class ProjectionQueryTest extends JpaFactory{
	
	@Test
	// select count(p) forom product p where p.category.name = :name;
	void selectProductCountByCatName() {
		
		var cb = em.getCriteriaBuilder();
		var cq = cb.createQuery(Long.class);
		var root = cq.from(Product.class);
		cq.select(cb.count(root));
		
		cq.where(cb.equal(root.get(Product_.category).get(Category_.name), "Handset"));		
		var query = em.createQuery(cq);
		var res = query.getSingleResult();
		System.out.println(res);
		
		
	}
	
	@Test
	//select sum(vd.subTotal) from VoucherDetail vd where vd.voucher.id = :id
		void selectTotalSumByVoucherId() {
			
			var cb = em.getCriteriaBuilder();
			var cq = cb.createQuery(Double.class);
			var root = cq.from(VoucherDetail.class);
			cq.multiselect(cb.sum(root.get(VoucherDetail_.subTotal)));
			
			cq.where(cb.equal(root.get(VoucherDetail_.voucher).get(Voucher_.id), 1));
			
			var query = em.createQuery(cq);
			var res = query.getSingleResult();
			System.out.println(res);
			
			
		}

}

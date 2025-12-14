package com.jdc.mkt.test.jpql;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Locale.Category;

import org.junit.jupiter.api.Test;

import com.jdc.mkt.test.util.JpaFactory;
import com.jdc.nnh.entity.dto.SelectCNameWithCount;
import com.jdc.query.Category_;
import com.jdc.query.Product;
import com.jdc.query.Product_;
import com.jdc.query.VoucherDetail;
import com.jdc.query.VoucherDetail_;
import com.jdc.query.Voucher_;

public class E_Projection_Query extends JpaFactory{
	
	
	/*
	 * select new com.jdc.nnh.entity.dto.SelectCNameWithCount(
				c.name,count(p)) from Product p join p.category c 
				       where p.category c
				       group by c.name
	 */
	void countByCategory() {
		var cb = em.getCriteriaBuilder();
		var cq = cb.createQuery(SelectCNameWithCount.class);
		
		var root = cq.from(Product.class);
		var path = root.get(Product_.category).get(Category_.name);
		cq.select(cb.construct
				(SelectCNameWithCount.class,
						path,
						cb.count(root)
						));
		
		cq.groupBy(path);
		
		var jpql = em.createQuery(cq);
		var list = jpql.getResultList();
		list.forEach(s -> System.out.println(s.category()+"\t" + s.count()));
		
		
//		System.out.println(selector.category()+"\t"+selector.count());
//		assertEquals(2, selector.count());
		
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

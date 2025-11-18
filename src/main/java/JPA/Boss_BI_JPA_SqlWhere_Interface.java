package JPA;

import java.math.BigDecimal;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import BI_Object.V_BILL;

@Repository
public interface Boss_BI_JPA_SqlWhere_Interface extends JpaRepository<V_BILL, Long> {

	// select total expense && health insurance last amount
	@Query(value = "SELECT SUM( " + "    CASE " + "        WHEN CATEGORIES = '1' THEN ( "
			+ "            (TOT_AMT - COALESCE(COMP_DISCOUNT, 0) - COALESCE(DISCOUNT_PTR, 0)- COALESCE(ACNT_DISCOUNT, 0)- COALESCE(DISCOUNT, 0)) "
			+ "            - (SELECT COALESCE(SUM(AMT), 0) " + "               FROM v_bilamt "
			+ "               WHERE bill_no = v_bill.bill_no " + "               AND ACTN_NO IN ('60','62','63')) "
			+ "        ) " + "        WHEN CATEGORIES = '2' THEN ( " + "            TOT_AMT "
			+ "            - COALESCE(DISCOUNT_PTR, 0) " + "            - COALESCE(ACNT_DISCOUNT, 0) "
			+ "            - COALESCE(DISCOUNT, 0) " + "            - COALESCE(COMP_DISCOUNT, 0) " + "        ) "
			+ "        ELSE 0 " + "    END " + ") AS totalPaid " + "FROM v_bill "
			+ "WHERE BILL_DATE BETWEEN :startDate AND :endDate " + "AND CATEGORIES <> '3'", nativeQuery = true)
	BigDecimal arrayTotalPaid(@Param("startDate") String startDate, @Param("endDate") String endDate);

	// select total expense && health insurance last amount
	@Query(value = "SELECT SUM( " + "    CASE " + "        WHEN CATEGORIES = '1' THEN ( "
			+ "            (TOT_AMT - COALESCE(COMP_DISCOUNT, 0) - COALESCE(DISCOUNT_PTR, 0)- COALESCE(ACNT_DISCOUNT, 0)- COALESCE(DISCOUNT, 0)) "
			+ "            - (SELECT COALESCE(SUM(AMT), 0) " + "               FROM v_bilamt "
			+ "               WHERE bill_no = v_bill.bill_no " + "               AND ACTN_NO IN ('60','62','63')) "
			+ "        ) " + "        WHEN CATEGORIES = '2' THEN ( " + "            TOT_AMT "
			+ "            - COALESCE(DISCOUNT_PTR, 0) " + "            - COALESCE(ACNT_DISCOUNT, 0) "
			+ "            - COALESCE(DISCOUNT, 0) " + "            - COALESCE(COMP_DISCOUNT, 0) " + "        ) "
			+ "        ELSE 0 " + "    END " + ") AS totalPaid " + "FROM v_bill "
			+ "WHERE BILL_DATE BETWEEN :startDate AND :endDate " + "AND CATEGORIES IN (:caseSelect) "
			+ "AND INP_OPD IN (:caseIO)", nativeQuery = true)
	BigDecimal arrayTotalPaid(@Param("startDate") String startDate, @Param("endDate") String endDate,
			@Param("caseSelect") List<String> caseSelect, @Param("caseIO") List<String> io);

	// select total expense && health insurance last amount && sql where
	@Query(value = "SELECT SUM( " + "    CASE " + "        WHEN CATEGORIES = '1' THEN ( "
			+ "            (TOT_AMT - COALESCE(COMP_DISCOUNT, 0) - COALESCE(DISCOUNT_PTR, 0)- COALESCE(ACNT_DISCOUNT, 0)- COALESCE(DISCOUNT, 0)) "
			+ "            - (SELECT COALESCE(SUM(AMT), 0) " + "               FROM v_bilamt "
			+ "               WHERE bill_no = v_bill.bill_no " + "               AND ACTN_NO IN ('60','62','63')) "
			+ "        ) " + "        WHEN CATEGORIES = '2' THEN ( " + "            TOT_AMT "
			+ "            - COALESCE(DISCOUNT_PTR, 0) " + "            - COALESCE(ACNT_DISCOUNT, 0) "
			+ "            - COALESCE(DISCOUNT, 0) " + "            - COALESCE(COMP_DISCOUNT, 0) " + "        ) "
			+ "        ELSE 0 " + "    END " + ") AS totalPaid " + "FROM v_bill "
			+ "WHERE BILL_DATE BETWEEN :startDate AND :endDate " + "AND CATEGORIES IN (:caseSelect) "
			+ "AND INP_OPD IN (:caseIO)", nativeQuery = true)
	BigDecimal arrayTotalPaid(@Param("startDate") String startDate, @Param("endDate") String endDate,
			@Param("caseSelect") List<String> caseSelect, @Param("caseIO") List<String> io,
			@Param("whereSelect") List<String> where);

	// select own expense last amount
	@Query(value = "SELECT SUM( " + "    TOT_AMT " + "    - COALESCE(DISCOUNT_PTR, 0) "
			+ "            (TOT_AMT - COALESCE(COMP_DISCOUNT, 0) - COALESCE(DISCOUNT_PTR, 0)- COALESCE(ACNT_DISCOUNT, 0)- COALESCE(DISCOUNT, 0)) "
			+ "    - COALESCE(PART_AMT, 0) " + ") AS totalPaid " + "FROM v_charge "
			+ "WHERE CASH_DATE BETWEEN :startDate AND :endDate", nativeQuery = true)
	BigDecimal findToOwnPaid(@Param("startDate") String startDate, @Param("endDate") String endDate);

	@Query(value = "SELECT SUM( " + "    CASE " + "        WHEN CATEGORIES = '1' THEN ( "
			+ "            (TOT_AMT - COALESCE(COMP_DISCOUNT, 0) - COALESCE(DISCOUNT_PTR, 0)- COALESCE(ACNT_DISCOUNT, 0)- COALESCE(DISCOUNT, 0)) "
			+ "            - (SELECT COALESCE(SUM(AMT), 0) " + "               FROM v_bilamt "
			+ "               WHERE bill_no = v_charge.bill_no " + "               AND ACTN_NO IN ('60','62','63')) "
			+ "        ) " + "        WHEN CATEGORIES = '2' THEN ( " + "            TOT_AMT "
			+ "            - COALESCE(DISCOUNT_PTR, 0) " + "            - COALESCE(ACNT_DISCOUNT, 0) "
			+ "            - COALESCE(DISCOUNT, 0) " + "            - COALESCE(COMP_DISCOUNT, 0) "
			+ "            - COALESCE(PART_AMT, 0) " + "        ) "
			+ "        ELSE (TOT_AMT - COALESCE(COMP_DISCOUNT, 0) - COALESCE(PART_AMT, 0)) " + "    END "
			+ ") AS totalPaid " + "FROM v_charge " + "WHERE CASH_DATE BETWEEN :startDate AND :endDate "
			+ "AND INP_OPD IN (:caseIO) " + "AND CATEGORIES IN (:caseSelect)", nativeQuery = true)
	BigDecimal findToOwnPaid(@Param("startDate") String startDate, @Param("endDate") String endDate,
			@Param("caseSelect") List<String> caseSelect, @Param("caseIO") List<String> io);

	// select own and case expense last amount
	@Query(value = "SELECT SUM( " + "    CASE " + "        WHEN CATEGORIES = '1' THEN ( "
			+ "            (TOT_AMT - COALESCE(COMP_DISCOUNT, 0) - COALESCE(DISCOUNT_PTR, 0)- COALESCE(ACNT_DISCOUNT, 0)- COALESCE(DISCOUNT, 0)) "
			+ "            - (SELECT COALESCE(SUM(AMT), 0) " + "               FROM v_bilamt "
			+ "               WHERE bill_no = v_charge.bill_no " + "               AND ACTN_NO IN ('60','62','63')) "
			+ "        ) " + "        WHEN CATEGORIES = '2' THEN ( " + "            TOT_AMT "
			+ "            - COALESCE(DISCOUNT_PTR, 0) " + "            - COALESCE(ACNT_DISCOUNT, 0) "
			+ "            - COALESCE(DISCOUNT, 0) " + "            - COALESCE(COMP_DISCOUNT, 0) "
			+ "            - COALESCE(PART_AMT, 0) " + "        ) "
			+ "        ELSE (TOT_AMT - COALESCE(COMP_DISCOUNT, 0) - COALESCE(PART_AMT, 0)) " + "    END "
			+ ") AS totalPaid " + "FROM v_charge " + "WHERE CASH_DATE BETWEEN :startDate AND :endDate "
			+ "AND INP_OPD IN (:caseIO) " + "AND CATEGORIES IN (:caseSelect)", nativeQuery = true)
	BigDecimal findToOwnPaid(@Param("startDate") String startDate, @Param("endDate") String endDate,
			@Param("caseSelect") List<String> caseSelect, @Param("caseIO") List<String> io,
			@Param("sqlWhere") List<String> sqlWhere);

}

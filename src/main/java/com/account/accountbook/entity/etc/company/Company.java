package com.account.accountbook.entity.etc.company;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import com.account.accountbook.entity.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Table(name = "company_tb")
public class Company extends BaseEntity {
  
  @Id
  @Column(name = "company_code")
  private String companyCode;

  @Column(name = "company_name")
  private String companyName;

  @Column(name = "company_type")
  private String companyType;

  @Column(name = "use_yn")
  private String useYn;
  
  @Column(name = "delete_yn")
  private String deleteYn;

}

package com.lao.core.entity.audit;

import com.lao.core.constant.Constant;
import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

/**
 * @author sfnvm
 */
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@SQLRestriction(value = Constant.Sql.RECORD_NOT_DELETED)
@FieldNameConstants
public class AuditTrail {

  @Column(name = "created_by", updatable = false)
  @CreatedBy
  private Long createdBy;

  @Column(name = "created_time", nullable = false, updatable = false)
  @CreationTimestamp
  @CreatedDate
  private Instant createdTime;

  @Column(name = "updated_by")
  @LastModifiedBy
  private Long updatedBy;

  @ColumnDefault("current_timestamp()")
  @Column(name = "updated_time")
  @UpdateTimestamp
  @LastModifiedDate
  @Version
  private Instant updatedTime;
}

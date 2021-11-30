package com.example.cartapp.model;

import java.util.Date;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

import com.example.cartapp.common.Types;

import org.hibernate.annotations.GenericGenerator;

import lombok.Data;

@Data
@MappedSuperclass
public class BaseModel {

    @Id
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "system-uuid", strategy = "uuid")
    private String id;

    private String createdBy;

    private String updatedBy;

    private Date updatedDate;

    private Date createdDate;

    private Types.StatusType status = Types.StatusType.INACTIVE;
    
    public void onSave(){
        if(id != null){
          setCreatedBy(getCreatedBy());
          setUpdatedDate(new Date());
        }else{
          setCreatedBy(getCreatedBy());
          setCreatedDate(new Date());
        }
      }
}

package ir.maktabsharif.base.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Builder;
import lombok.Getter;

@MappedSuperclass
public class BaseModel<ID extends Number> {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private ID id;
}

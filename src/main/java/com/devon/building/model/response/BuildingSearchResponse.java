package com.devon.building.model.response;

import com.devon.building.model.dto.AbstractDTO;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BuildingSearchResponse extends AbstractDTO {
    Long id;
    String name;
    String address;
    Integer numberOfBasement;
    String managerName;
    String managerPhone;
    Integer floorArea;
    String rentArea;
    Integer emptyArea;
    Integer price;
    String serviceFee;
    BigDecimal brokerageFee;
}

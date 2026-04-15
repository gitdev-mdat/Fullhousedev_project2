package com.devon.building.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class BuildingDTO extends AbstractDTO {
    @NotBlank(message = "Name Building not be Blank")
    private String name;
    private String street;
    private String ward;
    @NotBlank(message = "District not be Blank")
    private String district;
    private Long numberOfBasement;
    private Long floorArea;
    private String level;
    @NotEmpty(message = "Type Code is required")
    private List<String> typeCode;
    private String overtimeFee;
    private String electricityFee;
    private String deposit;
    private String payment;
    private String rentTime;
    private String decorationTime;
    private String rentPriceDescription;
    private String carFee;
    private String motoFee;
    private String waterFee;
    private String structure;
    private String direction;
    private String note;
    @NotBlank(message = "Rent area not be Blank")
    private String rentArea;
    private String managerName;
    @Pattern(regexp = "^\\d{10}$", message = "Phone number must not be less than 10 digit")
    private String managerPhoneNumber;
    private Long rentPrice;
    private String serviceFee;
    private double brokerageFee;
}

package org.techhub.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class JcbModel {

    private int jcbId;
    private String modelName;        // Must match DB column jcb_name
    private String location;         // Must match DB column location
    private String machineNo;
    private boolean status;
}

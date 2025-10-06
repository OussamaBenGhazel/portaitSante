package com.arabsoft.specifique.digimeh.model.framework;

import org.springframework.http.HttpHeaders;
import com.arabsoft.specifique.digimeh.exception.BusinessException;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ObjetRetour {
    public ObjetRetour(Object data) {
        this.data = data;
    }

    public ObjetRetour(String code, String messageException) {
        this.code = code;
        this.messageException = messageException;
    }

    public ObjetRetour(BusinessException businessException) {
        this.code = businessException.getCode();
        this.messageException = businessException.getMessage();
    }

    public ObjetRetour(String messageApproval) {
        this.messageApproval = messageApproval;
    }


    private String code;
    private String messageException;
    private String messageApproval ;
    private Object data;
}

package org.techhub.Exception;

public class JcbNotFoundException extends Exception {

    private int jcbId;

    public JcbNotFoundException(int jcbId) {
        this.jcbId = jcbId;
    }

    public String getErrorMsg() {
        return "JCB not Found Using id " + jcbId;
    }
}

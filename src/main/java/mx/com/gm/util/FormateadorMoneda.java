package mx.com.gm.util;

import java.text.DecimalFormat;
import org.springframework.stereotype.Component;

@Component("formateador")
public class FormateadorMoneda {

    public String moneda(double valor) {
        return new DecimalFormat("$#,##0.00").format(valor);
    }
}
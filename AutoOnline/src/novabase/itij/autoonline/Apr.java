package novabase.itij.autoonline;

import application.properties.Constants;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.jstl.core.Config;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.utils.AppUtils.Strings;

import org.apache.log4j.Logger;

public class Apr {

    private static Logger logger = Logger.getLogger(Apr.class);

    private Apr() {
    }

    public static String nullToZero(Object value) {
        if (value != null) {
            return value.toString();
        } else {
            return "0";
        }
    }

    public static String nullToEmpty(Object value) {
        if (value != null) {
            return value.toString();
        } else {
            return "";
        }
    }

    public static String nullToEmptyDate(Object value) {
        if (value != null) {
            return date((Date) value);
        } else {
            return "";
        }
    }

    public static String emptyToNull(Object value) {
        if (value != null && !value.equals("")) {
            return value.toString().trim();
        } else {
            return null;
        }
    }

    public static String value(Object value) {
        if (value != null && !value.equals("")) {
            return value.toString();
        } else {
            return "----";
        }
    }

    public static String getCMPArticle(VoPedidosRegisto pedido) {
        return pedido.getComentarios().length() > Constants.MAX_CMP_ARTICLE_CHARS ? pedido.getComentarios().substring(0, Constants.MAX_CMP_ARTICLE_CHARS) : pedido.getComentarios();
    }

    public static String substringComment(VoPedidosRegisto pedido) {
        return Constants.TIPO_CMP.equals(pedido.getTipoPedido())
                ? pedido.getComentarios().length() > Constants.MAX_CMP_ARTICLE_CHARS
                        ? Strings.defaultString(pedido.getComentarios()).substring(Constants.MAX_CMP_ARTICLE_CHARS, pedido.getComentarios().length())
                        : pedido.getComentarios()
                : pedido.getComentarios();
    }

    public static String date(Date value) {
        if (value == null) {
            return "----";
        } else {
            DateFormat dt = new SimpleDateFormat("dd-MM-yyyy");
            return dt.format(value);
        }
    }

    public static String datetime(Date value) {
        if (value == null) {
            return "----";
        } else {
            DateFormat dt = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
            return dt.format(value);
        }
    }

    public static String nullToEmptyDatetime(Object value) {
        if (value != null) {
            return datetime((Date) value);
        } else {
            return "";
        }
    }

    public static String money(Object value) {
        if (value == null) {
            return "----";
        } else {
            return Utils.formatMoneyValues(value.toString());
        }
    }

    public static String dateEmpty(Date value) {
        if (value == null) {
            return "";
        } else {
            DateFormat dt = new SimpleDateFormat("dd-MM-yyyy");
            return dt.format(value);
        }
    }

    public static String getI18nText(String key, HttpServletRequest request) {
        return getI18nText(key, "", request);
    }

    public static String getI18nText(String key, String defaultValue, HttpServletRequest request) {
        String text = defaultValue;
        try {
            if (Config.get(request.getSession(), Config.FMT_LOCALE) == null) {
                Config.set(request.getSession(), Config.FMT_LOCALE, new Locale("pt", "PT"));
            }
            ResourceBundle rb = ResourceBundle.getBundle("novabase.itij.autoonline.properties.content",
                    (Locale) Config.get(request.getSession(), Config.FMT_LOCALE));
            if (rb != null && rb.getString(key) != null) {
                text = rb.getString(key);
            }
        } catch (Exception e) {
            logger.warn("Não foi possível obter o texto para a chave: '" + key + "'", e);
        }
        return text;
    }

}

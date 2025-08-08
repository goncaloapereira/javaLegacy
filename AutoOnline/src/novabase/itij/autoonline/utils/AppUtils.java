/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.utils;

import application.properties.Constants;
import autoonline.codigos.Codigos;
import java.io.IOException;
import java.nio.charset.Charset;
import java.sql.ResultSet;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;
import java.util.Properties;
import novabase.itij.autoonline.Utils;
import org.apache.commons.collections.EnumerationUtils;
import org.apache.commons.lang.CharUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.apache.log4j.Logger;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class AppUtils {

    private final static Logger LOGGER = Logger.getLogger(AppUtils.class);

    // <editor-fold defaultstate="collapsed" desc="DateTime">
    public static class DateTime {

        public enum DatePattern {

            DATE {
                @Override
                public String toString() {
                    return "yyyy-MM-dd";
                }
            },
            DATE2 {
                @Override
                public String toString() {
                    return "dd-MM-yyyy";
                }
            },
            TIME {
                @Override
                public String toString() {
                    return "HH:mm:ss";
                }
            },
            DATE_TIME {
                @Override
                public String toString() {
                    return "yyyy-MM-dd HH:mm:ss";
                }
            },
            DATE_TIME2 {
                @Override
                public String toString() {
                    return "dd-MM-yyyy HH:mm:ss";
                }
            },
            DATE_TIME_NO_SECONDS {
                @Override
                public String toString() {
                    return "dd-MM-yyyy HH:mm";
                }
            },
            DATE_TIME2_ORACLE {
                @Override
                public String toString() {
                    return "dd-MM-yyyy HH24:MI:SS";
                }
            };

            public static String[] stringValues() {
                String[] values = new String[values().length];
                for (int i = 0; i < values.length; i++) {
                    values[i] = values()[i].toString();
                }
                return values;
            }
        }

        public static boolean isDate(String date, String pattern) {

            if (StringUtils.isEmpty(date)) {
                return false;
            }

            if (StringUtils.isEmpty(pattern)) {
                pattern = DatePattern.DATE.toString();
            }

            if (date.length() != pattern.length()) {
                return false;
            }

            SimpleDateFormat format = new SimpleDateFormat(pattern);
            format.setLenient(false);

            try {
                format.parse(date);
            } catch (ParseException ex) {
                return false;
            }

            return true;
        }

        public static boolean isNotDate(String str, String pattern) {
            return !isDate(str, pattern);
        }

        public static boolean isHigherDate(Date date) {
            return date.after(new Date());
        }

        public static String getTimeString(long time) {
            long[] timeSlot = new long[4];
            long aux = 0;
            timeSlot[3] = time % 1000;
            aux = time / 1000;
            timeSlot[2] = aux % 60;
            aux = aux / 60;
            timeSlot[1] = aux % 60;
            aux = aux / 60;
            timeSlot[0] = aux;

            return String.format("%1$02d:%2$02d:%3$02d'%4$03d", timeSlot[0], timeSlot[1], timeSlot[2], timeSlot[3]);
        }
    }
    // </editor-fold>

    // <editor-fold defaultstate="collapsed" desc="Enumerations">
    public static final class Enumerations extends EnumerationUtils {

        public static boolean contains(Enumeration enumeration, Object key) {
            return toList(enumeration).contains(key);
        }

    }
    // </editor-fold>

    public static class ContentType {

        public enum Type {

            XML("<?xml version='1.0' encoding='ISO-8859-1'?>") {
                @Override
                public String toString() {
                    return "text/xml";
                }
            },
            JSON("UTF-8") {
                @Override
                public String toString() {
                    return "application/json";
                }
            };

            public final String encoding;

            private Type(final String encoding) {
                this.encoding = encoding;
            }
        }
    }

    public static class Chars extends CharUtils {

        public final static Charset UTF_8 = Charset.forName("UTF-8");

        public final static char COMMA = ',', DOT = '.', COLON = ':', EMPTY = '\0';

    }

    public static class Strings extends StringUtils {

        public static boolean hasSomeEmpty(String... strs) {
            for (String s : strs) {
                if (isEmpty(s)) {
                    return true;
                }
            }
            return false;
        }

        public static String toFriendlyFormat(double d) {
            if (d == (long) d) {
                return String.format("%d", (long) d);
            } else {
                return String.format("%s", d);
            }
        }

    }

    public static class Numbers extends NumberUtils {

        public static double toDouble(final String units, final String decs) {
            return toDouble(String.format("%s.%s", Strings.defaultIfEmpty(units, "0"), Strings.defaultIfEmpty(decs, "00")));
        }

        public static double roundToDecimals(double d, int c) {
            return Utils.roundToDecimals(d, c);
        }

        public static double to2DecimalsNoRound(final String s) {
            final String[] split = StringUtils.split(s, Chars.DOT);
            String dec = Strings.EMPTY;
            if (split.length > 1) {
                dec = split[1].substring(0, split[1].length() > 1 ? 2 : 1);
            }
            return NumberUtils.toDouble(String.format("%s.%s", split.length > 0 ? split[0] : StringUtils.EMPTY, dec));
        }
    }

    public static class Internationalization {

        public final static Locale LOCALE_PT = new Locale("pt", "PT");

        public static String getPropertyValue(final String key) throws IOException {
            return getPropertyValue(key, null);
        }

        public static String getPropertyValue(final String key, String lang) throws IOException {

            lang = lang != null ? lang : Constants.LANGUAGE_PT;

            Properties prop = new Properties();
            prop.load(AppUtils.class.getResourceAsStream("/novabase/itij/autoonline/properties/content_" + lang + ".properties"));

            return prop.getProperty(key);

        }

    }

    public static final class UI {

        public static String getSelectOptions(String codeType, String currCode, String currValue, Boolean emptyOption, boolean semRevendedor) {
            String resultado = "";
            String selected = "";
            Codigos codigos = new Codigos();

            try {
                ResultSet rs = codigos.obtemCodigos(codeType, semRevendedor);
                if (emptyOption) {
                    resultado = "<option value=''>--escolha--</option>";
                }
                while (rs.next()) {
                    selected = (rs.getString(1).equals(currCode) || rs.getString(2).equals(currValue)) ? "selected" : "";
                    resultado = resultado + "<option " + selected + " value='" + rs.getString(1) + "'>" + rs.getString(2) + "</option>";
                }
                rs.close();
                codigos.closeConnection();
            } catch (Exception e) {
                LOGGER.error(e.getMessage(), e);
            };
            return resultado;
        }

        public static String getErrorCode(String message) {

            String code = "";

            if (message.substring(0, 6).equals("error.")) {
                if (message.substring(6, 13).equals("message")) {
                    switch (message.length() - 13) {
                        case 2:
                            code = " E0" + message.substring(13, message.length()) + " - ";
                            break;
                        case 1:
                            code = " E00" + message.substring(13, message.length()) + " - ";
                            break;
                        default:
                            code = " E" + message.substring(13, message.length()) + " - ";
                            break;
                    }
                }
            }

            return code;
        }

    }

}

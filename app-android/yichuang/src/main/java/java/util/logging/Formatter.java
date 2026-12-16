package java.util.logging;

import java.text.MessageFormat;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class Formatter {
    public abstract String format(LogRecord logRecord);

    public String getHead(Handler h) {
        return String.EMPTY;
    }

    public String getTail(Handler h) {
        return String.EMPTY;
    }

    public synchronized String formatMessage(LogRecord record) {
        String format = record.getMessage();
        ResourceBundle catalog = record.getResourceBundle();
        if (catalog != null) {
            try {
                format = catalog.getString(record.getMessage());
            } catch (MissingResourceException e) {
                format = record.getMessage();
            }
        }
        try {
            Object[] parameters = record.getParameters();
            if (parameters != null && parameters.length != 0) {
                if (format.indexOf("{0") < 0 && format.indexOf("{1") < 0 && format.indexOf("{2") < 0 && format.indexOf("{3") < 0) {
                    return format;
                }
                return MessageFormat.format(format, parameters);
            }
            return format;
        } catch (Exception e2) {
            return format;
        }
    }
}

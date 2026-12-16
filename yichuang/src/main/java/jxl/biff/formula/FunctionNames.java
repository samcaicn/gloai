package jxl.biff.formula;

import common.Logger;
import java.util.HashMap;
import java.util.Locale;
import java.util.ResourceBundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class FunctionNames {
    public static /* synthetic */ Class class$jxl$biff$formula$FunctionNames;
    private static Logger logger;
    private HashMap functions;
    private HashMap names;

    static {
        Class cls = class$jxl$biff$formula$FunctionNames;
        if (cls == null) {
            cls = class$("jxl.biff.formula.FunctionNames");
            class$jxl$biff$formula$FunctionNames = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public FunctionNames(Locale locale) {
        ResourceBundle bundle = ResourceBundle.getBundle("functions", locale);
        this.names = new HashMap(Function.functions.length);
        this.functions = new HashMap(Function.functions.length);
        int i2 = 0;
        while (true) {
            Function[] functionArr = Function.functions;
            if (i2 >= functionArr.length) {
                return;
            }
            Function function = functionArr[i2];
            String propertyName = function.getPropertyName();
            String string = propertyName.length() != 0 ? bundle.getString(propertyName) : null;
            if (string != null) {
                this.names.put(function, string);
                this.functions.put(string, function);
            }
            i2++;
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public Function getFunction(String str) {
        return (Function) this.functions.get(str);
    }

    public String getName(Function function) {
        return (String) this.names.get(function);
    }
}

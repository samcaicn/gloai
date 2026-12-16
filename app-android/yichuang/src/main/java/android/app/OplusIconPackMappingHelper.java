package android.app;

import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.oplus.theme.OplusThemeUtil;
import java.io.FileInputStream;
import java.io.InputStream;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
class OplusIconPackMappingHelper {
    public static final String MAPPING_NAME = "packMapping.xml";
    private static final String TAG = "IconPackMappingHelper";
    public static final ArrayMap<String, String> sMappingComponentMap = new ArrayMap<>();
    public static final ArrayMap<String, String> sMappingPackageMap = new ArrayMap<>();
    private static boolean sParsed = false;

    OplusIconPackMappingHelper() {
    }

    public static void parsePackMapping() {
        long time = System.currentTimeMillis();
        if (sParsed) {
            return;
        }
        Log.d(TAG, "start parsePackMapping");
        InputStream input = null;
        try {
            try {
                try {
                    input = new FileInputStream(OplusThemeUtil.SYSTEM_THEME_DEFAULT_PATH + MAPPING_NAME);
                    sMappingComponentMap.clear();
                    parseXml(input);
                    input.close();
                    input.close();
                    sParsed = true;
                    Log.e("lqc", "parsePackMapping-time : " + (System.currentTimeMillis() - time));
                } catch (Exception e) {
                    e.printStackTrace();
                    if (input != null) {
                        input.close();
                    }
                    sParsed = true;
                    Log.e("lqc", "parsePackMapping-time : " + (System.currentTimeMillis() - time));
                }
            } catch (Throwable th) {
                if (input != null) {
                    try {
                        input.close();
                    } catch (Exception e2) {
                        Log.e("parsePackMapping", "input error");
                        throw th;
                    }
                }
                sParsed = true;
                Log.e("lqc", "parsePackMapping-time : " + (System.currentTimeMillis() - time));
                throw th;
            }
        } catch (Exception e3) {
            Log.e("parsePackMapping", "input error");
        }
    }

    public static void parseXml(InputStream inStream) throws Exception {
        SAXParserFactory spf = SAXParserFactory.newInstance();
        SAXParser saxParser = spf.newSAXParser();
        saxParser.parse(inStream, new MappingXmlHandler());
        inStream.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class MappingXmlHandler extends DefaultHandler {
        MappingXmlHandler() {
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String uri, String localName, String name, Attributes attributes) {
            if (localName.equalsIgnoreCase("item")) {
                String componentName = attributes.getValue("component");
                String mappingComponent = attributes.getValue("mapping");
                int endIndex = componentName.indexOf("/");
                String packageName = "";
                if (endIndex > 0) {
                    packageName = componentName.substring(0, endIndex);
                }
                if (!TextUtils.isEmpty(componentName) && !TextUtils.isEmpty(mappingComponent)) {
                    OplusIconPackMappingHelper.sMappingComponentMap.put(componentName, mappingComponent);
                    OplusIconPackMappingHelper.sMappingPackageMap.put(packageName, mappingComponent);
                }
            }
        }
    }

    public static String getMappingComponent(String realComponent, String packageName) {
        String mappingComponent = sMappingComponentMap.get(realComponent);
        if (TextUtils.isEmpty(mappingComponent)) {
            return sMappingPackageMap.get(packageName);
        }
        return mappingComponent;
    }
}

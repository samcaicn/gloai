package android.view.viewdrag;

import android.app.Activity;
import android.common.OplusFeatureCache;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.telephony.OplusTelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.viewdrag.IROMManagerService;
import android.view.viewdrag.OplusSmartLoopDragShadowBuilder;
import android.view.viewdrag.OplusViewDragManager;
import android.widget.ITextViewWrapper;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSmartLoopFileViewDragProcessor extends OplusSmartLoopDragProcessor {
    private static final long BYTE_STEP = 1024;
    private static final String CLICK_LISTENER = "onclicklistener";
    private static final String CONTEXT_TARGET = "context";
    private static final String FILE_TYPE_7Z = "7z";
    private static final String FILE_TYPE_DOC = "doc";
    private static final String FILE_TYPE_DOCX = "docx";
    private static final String FILE_TYPE_EXCEL = "excel";
    private static final String FILE_TYPE_EXE = "exe";
    private static final String FILE_TYPE_HTML = "html";
    private static final String FILE_TYPE_PDF = "pdf";
    private static final String FILE_TYPE_PPT = "ppt";
    private static final String FILE_TYPE_RAR = "rar";
    private static final String FILE_TYPE_TXT = "txt";
    private static final String FILE_TYPE_XLS = "xls";
    private static final String FILE_TYPE_XLSX = "xlsx";
    private static final String FILE_TYPE_XML = "xml";
    private static final String FILE_TYPE_ZIP = "zip";
    private static final int INVALID_POS = -1;
    private static final String LONG_CLICK_LISTENER = "longclicklistener";
    private static final String LONG_CLICK_TARGET = "longclick";
    private static final int MAX_LEVEL = 5;
    private static final String PARENT_TARGET = "parent";
    private static final String SPECIAL_CHARACTER = "⌖";
    private static final String TAG = "OplusSmartLoopFileViewDragProcessor";
    private static final String TARGET_FIELD_INTENT = "intent";
    private static final String TARGET_FIELD_TAG = "tag";
    private static final String VIDEO_DIR = "/MicroMsg";
    private static final String VIDEO_TYPE = "mp4";
    private String mDir;
    private String mField;
    private Drawable mFileDrawable;
    private String mFileName;
    private int mFlag;
    private String mPath;
    private String mSuffix;
    private String mTarget;
    private String mTargetField;
    private int mType;
    private String mExtension = "";
    private long mFileSizeBytes = 0;

    @Override // android.view.viewdrag.OplusSmartLoopDragProcessor, android.view.viewdrag.IOplusViewDragProcessor
    public boolean isSupport(View view, OplusViewDragManager.BaseDragConfig dragConfig) {
        boolean isSupported = (dragConfig.getDragType() & 8) != 0;
        if (isSupported && (dragConfig instanceof OplusViewDragManager.ActivityDragConfig)) {
            OplusViewDragManager.ActivityDragConfig activityDragConfig = (OplusViewDragManager.ActivityDragConfig) dragConfig;
            OplusViewDragManager.ViewDragConfig viewDragConfig = OplusSmartLoopDragProcessFactory.getMatchConfig(activityDragConfig.getViewDragConfig(), view);
            if (viewDragConfig != null && viewDragConfig.getType() == 4) {
                Log.d(TAG, "For " + view + " viewDragConfig " + viewDragConfig.toString());
                this.mTarget = viewDragConfig.getTarget();
                this.mTargetField = viewDragConfig.getTargetField();
                this.mPath = viewDragConfig.getPath();
                this.mField = viewDragConfig.getField();
                this.mType = viewDragConfig.getType();
                this.mFlag = viewDragConfig.getFlag();
                this.mSuffix = viewDragConfig.getExtraPathSuffix();
                this.mDir = viewDragConfig.getDirectory();
            } else {
                isSupported = false;
            }
        }
        Log.d(TAG, "For " + view + " isSupported " + isSupported);
        return isSupported;
    }

    @Override // android.view.viewdrag.OplusSmartLoopDragProcessor, android.view.viewdrag.IOplusViewDragProcessor
    public void processView(View view, MotionEvent ev, int bitmapConfig, float bitmapScale, BiConsumer<ClipData, View.DragShadowBuilder> dragTask) {
        try {
            CharSequence text = "";
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                text = ((ITextViewWrapper) textView.getWrapper()).getText();
            }
            if (TextUtils.isEmpty(text)) {
                text = view.getViewWrapper().getContentDescription();
            }
            if (TextUtils.isEmpty(text)) {
                text = getAccessibilityText(view);
            }
            ClipData clipData = getClipData(view);
            if (clipData == null && !TextUtils.isEmpty(text)) {
                dragTask.accept(ClipData.newPlainText(OplusTelephonyManager.BUNDLE_CONTENT, text), new OplusSmartLoopDragShadowBuilder.SmartLoopDragTextBuilder(text.toString()));
            } else {
                dragTask.accept(clipData, new OplusSmartLoopDragShadowBuilder.SmartLoopDragFileBuilder(this.mFileName, getFileSize(), this.mFileDrawable));
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to processView " + view + " " + e.getMessage());
        }
    }

    private CharSequence getAccessibilityText(View view) {
        AccessibilityNodeInfo info = new AccessibilityNodeInfo();
        view.onInitializeAccessibilityNodeInfo(info);
        return TextUtils.isEmpty(info.getText()) ? info.getContentDescription() : info.getText();
    }

    public ClipData getClipData(View view) {
        if (view == null) {
            return null;
        }
        String str = this.mTarget;
        if (LONG_CLICK_LISTENER.equals(str)) {
            ClipData clipData4 = processLongClickListenerTarget(view);
            return clipData4;
        }
        if (PARENT_TARGET.equals(str)) {
            ClipData clipData5 = processParentTarget(view);
            return clipData5;
        }
        if (LONG_CLICK_TARGET.equals(str)) {
            ClipData clipData = processLongClickTarget(view);
            return clipData;
        }
        if (CONTEXT_TARGET.equals(str)) {
            ClipData clipData2 = processContextTarget(view);
            return clipData2;
        }
        if (CLICK_LISTENER.equals(str)) {
            ClipData clipData3 = processClickListenerTarget(view);
            return clipData3;
        }
        ClipData clipData6 = processOtherScenes(view);
        return clipData6;
    }

    private String getFileSize() {
        long j = this.mFileSizeBytes;
        if (0 < j && j <= 1048576) {
            double fileSize = j / 1024.0d;
            return String.format("%.1f KB", Double.valueOf(fileSize));
        }
        if (j > 1048576) {
            double fileSize2 = j / 1048576.0d;
            return String.format("%.1f MB", Double.valueOf(fileSize2));
        }
        return "";
    }

    private String getFileNameWithSuffix(String pathAndName) {
        if (TextUtils.isEmpty(pathAndName)) {
            Log.d(TAG, "getExtensionByPath: filePath is null");
            return "";
        }
        int start = pathAndName.lastIndexOf("/");
        return start != -1 ? pathAndName.substring(start + 1) : "";
    }

    private String getExtensionByPath(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            Log.d(TAG, "getExtensionByPath: filePath is null");
            return "";
        }
        int dotIndex = filePath.lastIndexOf(".");
        return (dotIndex == -1 || dotIndex >= filePath.length() + (-1)) ? "" : filePath.substring(dotIndex + 1);
    }

    private ClipData processLongClickTarget(View view) {
        Object startTarget;
        View targetView = getLongClickTarget(view);
        if (targetView == null) {
            return null;
        }
        if (TARGET_FIELD_TAG.equals(this.mTargetField)) {
            startTarget = targetView.getTag();
        } else {
            startTarget = getDeclaredObject(targetView, this.mTargetField, View.class);
        }
        Object fullPath = getFieldObject(startTarget);
        if (!(fullPath instanceof String)) {
            Log.e(TAG, " fullPath string");
            return null;
        }
        return getClipData((String) fullPath, view.getContext());
    }

    private ClipData processContextTarget(View view) {
        Context context = view.getContext();
        if (!(context instanceof Activity)) {
            return null;
        }
        String path = null;
        if ("intent".equals(this.mTargetField)) {
            Intent intent = ((Activity) context).getIntent();
            if (intent == null) {
                return null;
            }
            path = intent.getStringExtra(this.mField);
        } else {
            Object fullPath = getFieldObject(context);
            if (fullPath instanceof String) {
                path = (String) fullPath;
            }
        }
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        return getClipData(path, context);
    }

    private View getLongClickTarget(View view) {
        View currentView = view;
        while (currentView != null) {
            if (currentView.isLongClickable()) {
                return currentView;
            }
            Object parent = currentView.getParent();
            if (!(parent instanceof View)) {
                return null;
            }
            currentView = (View) parent;
        }
        return null;
    }

    private ClipData processClickListenerTarget(View view) {
        View targetView = getClickListenerTarget(view);
        if (targetView == null) {
            Log.e(TAG, " can't find click listener view");
            return null;
        }
        Object listenerInfo = getDeclaredObject(targetView, "mListenerInfo", View.class);
        Object listener = null;
        if (listenerInfo != null) {
            listener = getDeclaredObject(listenerInfo, "mOnClickListener", listenerInfo.getClass());
        }
        Object fullPath = getFieldObject(listener);
        if (!(fullPath instanceof String)) {
            return null;
        }
        return getClipData((String) fullPath, view.getContext());
    }

    private ClipData processOtherScenes(View view) {
        Object startTarget = view;
        String str = this.mTargetField;
        if (str != null) {
            startTarget = getDeclaredObject(view, str, view.getClass());
        }
        Object fullPath = getFieldObject(startTarget);
        if (fullPath instanceof String) {
            return getClipData((String) fullPath, view.getContext());
        }
        return null;
    }

    private ClipData processParentTarget(View view) {
        Object target = null;
        for (Object startObject = view.getParent(); startObject instanceof View; startObject = ((View) startObject).getParent()) {
            String str = this.mTargetField;
            if (str != null) {
                target = getDeclaredObject(startObject, str, startObject.getClass());
            }
            Object fullPath = getFieldObject(target);
            if (fullPath instanceof String) {
                return getClipData((String) fullPath, view.getContext());
            }
        }
        return null;
    }

    private ClipData processLongClickListenerTarget(View view) {
        View targetView = getLongClickListenerTarget(view);
        if (targetView == null) {
            Log.e(TAG, " can't find click listener view");
            return null;
        }
        Object listenerInfo = getDeclaredObject(targetView, "mListenerInfo", View.class);
        Object listener = null;
        if (listenerInfo != null) {
            listener = getDeclaredObject(listenerInfo, "mOnLongClickListener", listenerInfo.getClass());
        }
        Object fullPath = getFieldObject(listener);
        if (!(fullPath instanceof String)) {
            Log.e(TAG, " processLongClickListenerTarget fullPath");
            return null;
        }
        return getClipData((String) fullPath, view.getContext());
    }

    private View getLongClickListenerTarget(View view) {
        View currentView = view;
        while (currentView != null) {
            if (currentView.hasOnLongClickListeners()) {
                return currentView;
            }
            Object parent = currentView.getParent();
            if (!(parent instanceof View)) {
                return null;
            }
            currentView = (View) parent;
        }
        return null;
    }

    private View getClickListenerTarget(View view) {
        View currentView = view;
        while (currentView != null) {
            if (currentView.hasOnClickListeners()) {
                return currentView;
            }
            Object parent = currentView.getParent();
            if (!(parent instanceof View)) {
                return null;
            }
            currentView = (View) parent;
        }
        return null;
    }

    private Object searchFieldObject(List<String> typePrefixList, String searchFieldName, List<Object> searchList, int depth) {
        Object object;
        boolean searchChild = true;
        if (depth > typePrefixList.size()) {
            searchChild = false;
        }
        for (Object obj : searchList) {
            Class<?> clazz = obj.getClass();
            if (!searchChild) {
                if ("String".equals(searchFieldName)) {
                    List<Object> resultList = getSearchObjects(obj, searchFieldName, clazz, 1);
                    object = getVideoValidPath(resultList);
                } else {
                    object = getDeclaredObject(obj, searchFieldName, clazz);
                }
                if (object != null) {
                    return object;
                }
            } else {
                String typePrefix = typePrefixList.get(depth - 1);
                List<Object> toSearchObjects = getSearchObjects(obj, typePrefix, clazz, 5);
                Object result = searchFieldObject(typePrefixList, searchFieldName, toSearchObjects, depth + 1);
                if (result != null) {
                    searchList.clear();
                    toSearchObjects.clear();
                    return result;
                }
            }
        }
        return null;
    }

    private Object getFieldObject(Object obj) {
        if (obj == null || TextUtils.isEmpty(this.mField)) {
            Log.e(TAG, "getFieldObject mField isEmpty");
            return null;
        }
        List<String> prefixList = new ArrayList<>();
        initPrefixList(prefixList);
        List<Object> searchList = new ArrayList<>();
        searchList.add(obj);
        try {
            Object result = searchFieldObject(prefixList, this.mField, searchList, 1);
            return result;
        } catch (Exception e) {
            Log.e(TAG, "getFieldObject catch Exception");
            return null;
        }
    }

    private void initPrefixList(List<String> prefixList) {
        if (TextUtils.isEmpty(this.mPath)) {
            return;
        }
        String[] splitStrings = this.mPath.split(";");
        for (String item : splitStrings) {
            if (!TextUtils.isEmpty(item)) {
                prefixList.add(item);
            }
        }
    }

    private ClipData getClipData(String fullPath, Context context) {
        File file = getFile(fullPath, context);
        if (file == null || !file.exists()) {
            return null;
        }
        long length = file.length();
        this.mFileSizeBytes = length;
        if (length < 0) {
            Log.e(TAG, "getClipData: file over size limit = " + this.mFileSizeBytes);
            return null;
        }
        try {
            try {
                ParcelFileDescriptor fileDescriptor2 = ParcelFileDescriptor.open(file, 805306368);
                Uri fileUri = null;
                IBinder rombinder = ((IOplusViewDragManager) OplusFeatureCache.getOrCreate(IOplusViewDragManager.DEFAULT, new Object[0])).getRomBinder();
                if (rombinder != null) {
                    fileUri = IROMManagerService.Stub.asInterface(rombinder).getDragUriFromFile(fileDescriptor2, file.getPath(), this.mFileName);
                }
                if (fileUri == null) {
                    Log.d(TAG, "getClipData: fileUri null");
                    if (fileDescriptor2 != null) {
                        try {
                            fileDescriptor2.close();
                        } catch (IOException e) {
                            Log.e(TAG, "close file descriptor io exception");
                        }
                    }
                    return null;
                }
                ClipData clipData = ClipData.newUri(context.getContentResolver(), "Document", fileUri);
                if (fileDescriptor2 != null) {
                    try {
                        fileDescriptor2.close();
                    } catch (IOException e2) {
                        Log.e(TAG, "close file descriptor io exception");
                    }
                }
                return clipData;
            } catch (IOException e3) {
                Log.e(TAG, "open file io exception");
                return null;
            }
        } catch (Throwable th) {
            Log.e(TAG, "get clipdata th = " + th.toString());
            return null;
        }
    }

    private File getFile(String path, Context context) {
        if (path == null || context == null) {
            return null;
        }
        File file = new File(path);
        if (!file.exists()) {
            if (this.mFlag == 1) {
                return customizeProcessVideoFile(path, context);
            }
            initFileInfo(file, context);
            return searchFileAddExtraString(path + SPECIAL_CHARACTER);
        }
        initFileInfo(file, context);
        return file;
    }

    private File customizeProcessVideoFile(String path, Context context) {
        File externalFile;
        File file = null;
        if (context.getDataDir() != null) {
            File startFile = new File(context.getDataDir().getPath() + VIDEO_DIR);
            if (startFile.exists()) {
                file = traverseForFile(path, startFile, context);
            }
        }
        if ((file == null || !file.exists()) && (externalFile = context.getExternalFilesDir(null)) != null && externalFile.getParentFile() != null) {
            File externalStartFile = new File(externalFile.getParentFile().getPath() + VIDEO_DIR);
            if (externalStartFile.exists()) {
                return traverseForFile(path, externalStartFile, context);
            }
            return file;
        }
        return file;
    }

    private void initFileInfo(File file, Context context) {
        if (file == null) {
            return;
        }
        String fileNameWithSuffix = getFileNameWithSuffix(file.getPath());
        this.mFileName = fileNameWithSuffix;
        if (fileNameWithSuffix.contains(SPECIAL_CHARACTER)) {
            this.mFileName = this.mFileName.replace(SPECIAL_CHARACTER, "");
        }
        this.mExtension = getExtensionByPath(file.getPath());
        this.mFileDrawable = getFileDrawable(this.mExtension, context);
    }

    private Drawable getFileDrawable(String extension, Context context) {
        if (FILE_TYPE_7Z.equals(extension)) {
            Drawable drawable = context.getResources().getDrawable(201851073);
            return drawable;
        }
        if (FILE_TYPE_DOC.equals(extension)) {
            Drawable drawable2 = context.getResources().getDrawable(201851106);
            return drawable2;
        }
        if (FILE_TYPE_DOCX.equals(extension)) {
            Drawable drawable3 = context.getResources().getDrawable(201851106);
            return drawable3;
        }
        if ("excel".equals(extension)) {
            Drawable drawable4 = context.getResources().getDrawable(201851083);
            return drawable4;
        }
        if (FILE_TYPE_EXE.equals(extension)) {
            Drawable drawable5 = context.getResources().getDrawable(201851084);
            return drawable5;
        }
        if (FILE_TYPE_HTML.equals(extension)) {
            Drawable drawable6 = context.getResources().getDrawable(201851086);
            return drawable6;
        }
        if ("pdf".equals(extension)) {
            Drawable drawable7 = context.getResources().getDrawable(201851096);
            return drawable7;
        }
        if ("ppt".equals(extension)) {
            Drawable drawable8 = context.getResources().getDrawable(201851097);
            return drawable8;
        }
        if (FILE_TYPE_RAR.equals(extension)) {
            Drawable drawable9 = context.getResources().getDrawable(201851099);
            return drawable9;
        }
        if ("txt".equals(extension)) {
            Drawable drawable10 = context.getResources().getDrawable(201850992);
            return drawable10;
        }
        if (FILE_TYPE_XLS.equals(extension)) {
            Drawable drawable11 = context.getResources().getDrawable(201851083);
            return drawable11;
        }
        if (FILE_TYPE_XLSX.equals(extension)) {
            Drawable drawable12 = context.getResources().getDrawable(201851083);
            return drawable12;
        }
        if ("xml".equals(extension)) {
            Drawable drawable13 = context.getResources().getDrawable(201851086);
            return drawable13;
        }
        if (FILE_TYPE_ZIP.equals(extension)) {
            Drawable drawable14 = context.getResources().getDrawable(201851108);
            return drawable14;
        }
        Drawable drawable15 = context.getResources().getDrawable(201851102);
        return drawable15;
    }

    private File searchFileAddExtraString(String path) {
        File file = new File(path);
        if (file.exists() && file.length() <= 1024) {
            StringBuilder textBuilder = new StringBuilder();
            try {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                while (true) {
                    String line = reader.readLine();
                    if (line == null) {
                        break;
                    }
                    textBuilder.append(line);
                }
                reader.close();
            } catch (IOException e) {
                Log.e(TAG, "get file fail");
            }
            if (TextUtils.isEmpty(textBuilder)) {
                Log.i(TAG, "can't find file");
                return null;
            }
            File dirFile = file.getParentFile();
            if (dirFile == null) {
                return null;
            }
            List<File> files = new ArrayList<>();
            searchFileFromRef(dirFile, textBuilder.toString(), files);
            if (files.isEmpty()) {
                return null;
            }
            File file2 = files.get(0);
            this.mFileSizeBytes = file2.length();
            for (File newFile : files) {
                StringBuilder textBuilder2 = textBuilder;
                if (newFile.length() > this.mFileSizeBytes) {
                    file2 = newFile;
                }
                textBuilder = textBuilder2;
            }
            if (file2.length() < 1024) {
                Log.e(TAG, " not file");
                return null;
            }
            return file2;
        }
        return null;
    }

    private List<Object> getSearchObjects(Object obj, String searchName, Class<?> clazz, int maxDepth) {
        Object fieldObj;
        List<Object> searchObjects = new ArrayList<>();
        for (int depth = 0; clazz != null && depth < maxDepth; depth++) {
            Field[] fields = clazz.getDeclaredFields();
            for (Field field : fields) {
                String typeName = field.getType().getName();
                if (typeName.contains(searchName) && (fieldObj = getDeclaredObjectByField(field, obj)) != null) {
                    searchObjects.add(fieldObj);
                }
            }
            clazz = clazz.getSuperclass();
        }
        return searchObjects;
    }

    private Object getDeclaredObject(Object instance, String reflectName, Class<?> clazz) {
        if (reflectName == null || instance == null || clazz == null) {
            return null;
        }
        try {
            Field field = clazz.getDeclaredField(reflectName);
            return getDeclaredObjectByField(field, instance);
        } catch (NoSuchFieldException e) {
            if (clazz.getSuperclass() == null) {
                return null;
            }
            return getDeclaredObject(instance, reflectName, clazz.getSuperclass());
        }
    }

    private Object getDeclaredObjectByField(Field field, Object instance) {
        try {
            field.setAccessible(true);
            return field.get(instance);
        } catch (IllegalAccessException e) {
            Log.d(TAG, "IllegalAccessException in get " + field.getName());
            return null;
        } catch (IllegalArgumentException e2) {
            Log.d(TAG, "IllegalArgumentException in get " + field.getName());
            return null;
        }
    }

    private void searchFileFromOneDirectory(File directory, String name, List<File> result) {
        if (!directory.exists() || !directory.isDirectory()) {
            return;
        }
        File file = new File(directory.getPath() + "/" + name);
        if (file.exists()) {
            result.add(file);
        }
    }

    private void searchFileFromRef(File directory, String name, List<File> result) {
        File[] subDirs;
        if (!directory.exists()) {
            return;
        }
        File file = new File(directory.getPath() + "/.ref");
        if (!file.exists() || !file.isDirectory() || (subDirs = file.listFiles()) == null || subDirs.length == 0) {
            return;
        }
        for (File subDir : subDirs) {
            if (subDir != null && subDir.isDirectory()) {
                File subFile = new File(subDir.getPath() + "/" + name);
                if (subFile.exists()) {
                    result.add(subFile);
                }
            }
        }
    }

    private Object getVideoValidPath(List<Object> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        for (Object item : list) {
            if ((item instanceof String) && VIDEO_TYPE.equals(getExtensionByPath((String) item))) {
                return item;
            }
        }
        return null;
    }

    private File traverseForFile(String fileName, File dataDir, Context context) {
        if (TextUtils.isEmpty(fileName) || TextUtils.isEmpty(this.mDir)) {
            return null;
        }
        List<File> dirList = new ArrayList<>();
        File[] subDirs = dataDir.listFiles();
        if (subDirs != null) {
            for (File subDir : subDirs) {
                if (subDir != null && subDir.isDirectory()) {
                    File file = new File(subDir.getPath() + "/" + this.mDir);
                    if (file.exists()) {
                        dirList.add(file);
                    }
                }
            }
        }
        if (dirList.isEmpty()) {
            return null;
        }
        List<File> fileList = new ArrayList<>();
        if (TextUtils.isEmpty(this.mSuffix)) {
            for (File file2 : dirList) {
                searchFileFromOneDirectory(file2, fileName, fileList);
            }
        } else {
            String[] splitStrings = this.mSuffix.split(";");
            for (File file3 : dirList) {
                for (String suffix : splitStrings) {
                    String tmpPath = fileName + suffix;
                    searchFileFromOneDirectory(file3, tmpPath, fileList);
                }
            }
        }
        if (fileList.isEmpty()) {
            return null;
        }
        File findFile = fileList.get(0);
        initFileInfo(findFile, context);
        if (findFile.getName().contains(SPECIAL_CHARACTER)) {
            return searchFileAddExtraString(findFile.getPath());
        }
        return findFile;
    }
}

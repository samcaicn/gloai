package android.os;

import android.util.Slog;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TheiaBfsEvent {
    private static final int BACK_KEY_CODE = 4;
    private static final int CAT_TIME = 8000;
    private static final String ERROR_FORMATTING_FILE_TIMESTAMP = "Error create file timestamp";
    private static final String ERROR_FORMATTING_TIMESTAMP = "Error formatting timestamp";
    private static final String FILE_EXTENSION = ".txt";
    private static final String FILE_PREFIX = "bfs_";
    private static final int HOME_KEY_CODE = 3;
    private static final long MAX_FILE_SIZE = 94371840;
    private static final int POWER_KEY_CODE = 26;
    private static final int RECENT_KEY_CODE = 187;
    private static final String RESULT_FOLDER = "/data/persist_log/theia30/";
    public static final String TAG = "TheiaBfsEvent";
    private static final int VOLUME_DOWN_KEY_CODE = 25;
    private static final int VOLUME_UP_KEY_CODE = 24;
    private static volatile TheiaBfsEvent sTheiaUtil;
    private String mCurrentFilePath;
    private Runnable mDelayedTask;
    private static final Pattern POINTER_COUNT_PATTERN = Pattern.compile("pointerCount=(\\d+)");
    private static final Pattern ACTION_PATTERN = Pattern.compile("action=(\\w+)");
    private static final Pattern X_PATTERN = Pattern.compile("x\\[0]=(\\d+\\.\\d+)");
    private static final Pattern Y_PATTERN = Pattern.compile("y\\[0]=(\\d+\\.\\d+)");
    private static InputBuffer sInputBuffer = new InputBuffer();
    private static KeyEventBuffer sKeyEventBuffer = new KeyEventBuffer();
    private Handler mHandler = new Handler();
    private boolean mDelayInProgress = false;
    private StringBuilder mInput = new StringBuilder(128);
    private StringBuilder mState = new StringBuilder(128);
    private EventName mEventName = new EventName();

    private TheiaBfsEvent() {
    }

    public static TheiaBfsEvent getInstance() {
        if (sTheiaUtil == null) {
            synchronized (TheiaBfsEvent.class) {
                if (sTheiaUtil == null) {
                    sTheiaUtil = new TheiaBfsEvent();
                }
            }
        }
        return sTheiaUtil;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getEventName(long eventId) {
        Map<Long, String> eventMap = EventName.createEventIdMap();
        String eventNameString = eventMap.get(Long.valueOf(eventId));
        if (eventNameString == null) {
            return "theia event";
        }
        return eventNameString;
    }

    public void doCatchData(String mstring, final long eventId) {
        if (this.mDelayInProgress) {
            return;
        }
        this.mHandler.removeCallbacks(this.mDelayedTask);
        this.mDelayInProgress = true;
        final String getTheiaTime = getEventName(eventId) + " time : " + timestampshow(System.currentTimeMillis());
        Slog.v(TAG, "Theia_bfs_catch_data doCatchData  666");
        this.mDelayedTask = new Runnable() { // from class: android.os.TheiaBfsEvent.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v3, types: [android.os.TheiaBfsEvent] */
            @Override // java.lang.Runnable
            public void run() {
                String str = "doCatchData finish";
                try {
                    try {
                        Slog.v(TheiaBfsEvent.TAG, "doCatchData start ");
                        TheiaBfsEvent.this.saveResultBfs(TheiaBfsEvent.this.getInputData(), TheiaBfsEvent.this.getKeyEventData(), TheiaBfsEvent.this.getEventName(eventId), getTheiaTime);
                    } catch (Exception e) {
                        Slog.e(TheiaBfsEvent.TAG, "doCatchData error");
                    }
                } finally {
                    Slog.v(TheiaBfsEvent.TAG, str);
                    TheiaBfsEvent.this.mDelayInProgress = false;
                }
            }
        };
        this.mHandler.postDelayed(this.mDelayedTask, 8000L);
    }

    public String analysisInputEvent(String eventString, String allow) {
        String inputdata = "touch: 0, 0, , Timestamp: 000000";
        if (allow.contains("theia_bfs_data_catch")) {
            Matcher pointerCountMatcher = POINTER_COUNT_PATTERN.matcher(eventString);
            Matcher actionMatcher = ACTION_PATTERN.matcher(eventString);
            Matcher xMatcher = X_PATTERN.matcher(eventString);
            Matcher yMatcher = Y_PATTERN.matcher(eventString);
            try {
                if (pointerCountMatcher.find() && actionMatcher.find() && xMatcher.find() && yMatcher.find()) {
                    String pointerCountValue = pointerCountMatcher.group(1);
                    String action = actionMatcher.group(1);
                    String x = xMatcher.group(1);
                    String y = yMatcher.group(1);
                    long timestamp = System.currentTimeMillis();
                    this.mInput.setLength(0);
                    this.mInput.append("action = ").append(action).append(" x = ").append(x).append(", y = ").append(y).append(", pointercount = ").append(pointerCountValue).append(", Timestamp: ").append(timestampshow(timestamp));
                    inputdata = this.mInput.toString();
                }
            } catch (Exception e) {
                Slog.e(TAG, "analysisInputEvent error");
            }
        }
        sInputBuffer.addData(inputdata);
        return inputdata;
    }

    public void setKeyEvents(boolean interactive, int keyCode, String bfsFaultDefault) {
        if (bfsFaultDefault.contains("theia_bfs_data_catch")) {
            handleBfsFaultKeyEvent(interactive, keyCode);
        }
    }

    private void handleBfsFaultKeyEvent(boolean interactive, int keyCode) {
        String keyeventdata;
        long timestamp = System.currentTimeMillis();
        this.mState.setLength(0);
        if (interactive) {
            this.mState.append("screen state is on ");
        } else {
            this.mState.append("screen state is off");
        }
        this.mState.append(", " + timestampshow(timestamp));
        switch (keyCode) {
            case 3:
                keyeventdata = "Home key, " + this.mState.toString();
                break;
            case 4:
                keyeventdata = "Back key, " + this.mState.toString();
                break;
            case 24:
                keyeventdata = "Volume up, " + this.mState.toString();
                break;
            case 25:
                keyeventdata = "Volume down, " + this.mState.toString();
                break;
            case 26:
                keyeventdata = "Power key, " + timestampshow(timestamp);
                break;
            case 187:
                keyeventdata = "RecentTask key, " + timestampshow(timestamp);
                break;
            default:
                keyeventdata = "No key , " + timestampshow(timestamp);
                break;
        }
        if (!" ".equals(keyeventdata)) {
            sKeyEventBuffer.addData(keyeventdata);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> getKeyEventData() {
        if (sKeyEventBuffer != null) {
            List<String> data = sKeyEventBuffer.getData();
            if (!data.isEmpty()) {
                return data;
            }
        }
        return Collections.singletonList("No keyData");
    }

    private static String timestampshow(long timestamp) {
        try {
            Instant instant = Instant.ofEpochMilli(timestamp);
            ZonedDateTime zdt = instant.atZone(ZoneId.systemDefault());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
            return formatter.format(zdt);
        } catch (Exception e) {
            return ERROR_FORMATTING_TIMESTAMP;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> getInputData() {
        if (sInputBuffer != null) {
            List<String> data = sInputBuffer.getData();
            if (!data.isEmpty()) {
                return data;
            }
        }
        return Collections.singletonList("No inputData");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class InputBuffer {
        private static final int M_MAX_CAPACITY = 500;
        private List<String> mBuffer = new ArrayList();

        public void addData(String data) {
            if (this.mBuffer.size() >= 500) {
                this.mBuffer.remove(0);
            }
            this.mBuffer.add(data);
        }

        public List<String> getData() {
            return this.mBuffer;
        }

        public void clearData() {
            this.mBuffer.clear();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class KeyEventBuffer {
        private final int mMaxCapacity = 500;
        private List<String> mBuffer = new ArrayList();

        public void addData(String data) {
            if (this.mBuffer.size() >= 500) {
                this.mBuffer.remove(0);
            }
            this.mBuffer.add(data);
        }

        public List<String> getData() {
            return this.mBuffer;
        }

        public void clearData() {
            this.mBuffer.clear();
        }
    }

    public void saveResultBfs(List<String> inputData, List<String> keyEventData, String goal, String eventtime) {
        if (inputData.isEmpty() && keyEventData.isEmpty()) {
            Slog.v(TAG, " Data IsEmpty. ");
            return;
        }
        createNewFile(goal);
        Slog.v(TAG, " mCurrentFilePath = " + this.mCurrentFilePath);
        if (this.mCurrentFilePath == null) {
            Slog.e(TAG, " no available path. ");
            return;
        }
        List<String> dataToWrite = new ArrayList<>();
        dataToWrite.addAll(inputData);
        dataToWrite.addAll(keyEventData);
        dataToWrite.add(eventtime);
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(this.mCurrentFilePath, true));
            try {
                writeDataTobfsFilenew(writer, dataToWrite);
                writer.close();
            } finally {
            }
        } catch (IOException e) {
            Slog.e(TAG, "BufferedWriter error");
        }
        this.mCurrentFilePath = null;
    }

    private void createNewFile(String goal) {
        String folderPath = findFolderPathNew(RESULT_FOLDER);
        Slog.v(TAG, " folderPath : " + folderPath + ", goal = " + goal);
        if (folderPath != null) {
            this.mCurrentFilePath = folderPath + "/" + getFileNameWithTimestamp();
        }
    }

    private String findFolderPathWithGoal(String rootFolderPath, final String goal) {
        try {
            Path rootPath = Paths.get(rootFolderPath, new String[0]);
            if (Files.exists(rootPath, new LinkOption[0]) && Files.isDirectory(rootPath, new LinkOption[0])) {
                Stream<Path> stream = Files.walk(rootPath, new FileVisitOption[0]);
                try {
                    String str = (String) stream.filter(new Predicate() { // from class: android.os.TheiaBfsEvent$$ExternalSyntheticLambda1
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            boolean isDirectory;
                            isDirectory = Files.isDirectory((Path) obj, new LinkOption[0]);
                            return isDirectory;
                        }
                    }).filter(new Predicate() { // from class: android.os.TheiaBfsEvent$$ExternalSyntheticLambda2
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            boolean contains;
                            contains = ((Path) obj).getFileName().toString().contains(goal);
                            return contains;
                        }
                    }).map(new Function() { // from class: android.os.TheiaBfsEvent$$ExternalSyntheticLambda3
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return ((Path) obj).toString();
                        }
                    }).findFirst().orElse(null);
                    if (stream != null) {
                        stream.close();
                    }
                    return str;
                } finally {
                }
            }
        } catch (IOException e) {
        }
        return null;
    }

    private String findFolderPathNew(String rootFolderPath) {
        try {
            Path rootPath = Paths.get(rootFolderPath, new String[0]);
            if (Files.exists(rootPath, new LinkOption[0]) && Files.isDirectory(rootPath, new LinkOption[0])) {
                Stream<Path> stream = Files.list(rootPath);
                try {
                    Optional<Path> folderOptional = stream.filter(new Predicate() { // from class: android.os.TheiaBfsEvent$$ExternalSyntheticLambda0
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            boolean isDirectory;
                            isDirectory = Files.isDirectory((Path) obj, new LinkOption[0]);
                            return isDirectory;
                        }
                    }).findFirst();
                    if (folderOptional.isPresent()) {
                        String path = folderOptional.get().toString();
                        if (stream != null) {
                            stream.close();
                        }
                        return path;
                    }
                    if (stream != null) {
                        stream.close();
                        return null;
                    }
                    return null;
                } finally {
                }
            }
            return null;
        } catch (IOException e) {
            Slog.e(TAG, "not file name");
            return null;
        }
    }

    private void writeDataTobfsFilenew(BufferedWriter writer, List<String> data) throws IOException {
        for (String line : data) {
            writer.write(line);
            writer.newLine();
        }
    }

    private void writeDataToFile(BufferedWriter writer, List<String> data) throws IOException {
        for (String line : data) {
            writer.write(line);
            writer.newLine();
        }
    }

    private void writeDataToFilenew(BufferedWriter writer, List<String> data) throws IOException {
        Set<String> uniqueLines = new HashSet<>();
        for (String line : data) {
            if (!uniqueLines.contains(line)) {
                writer.write(line);
                writer.newLine();
                uniqueLines.add(line);
            }
        }
    }

    private String getFileNameWithTimestamp() {
        try {
            Instant now = Instant.now();
            ZonedDateTime zdt = now.atZone(ZoneId.systemDefault());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
            String timestamp = formatter.format(zdt);
            return FILE_PREFIX + timestamp + FILE_EXTENSION;
        } catch (Exception e) {
            return ERROR_FORMATTING_FILE_TIMESTAMP;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class EventName {
        private static Map<Long, String> sEventMap;

        public EventName() {
            sEventMap = new HashMap();
            sEventMap.put(1L, "appBootTimeout");
            sEventMap.put(2L, "activityPauseTimeout");
            sEventMap.put(1L, "appBootTimeout");
            sEventMap.put(2L, "activityPauseTimeout");
            sEventMap.put(3L, "anr");
            sEventMap.put(4L, "uiTimeout");
            sEventMap.put(5L, "appCrash");
            sEventMap.put(257L, "noFocusWindow");
            sEventMap.put(258L, "transparentWindow");
            sEventMap.put(259L, "appTransitionTimeout");
            sEventMap.put(260L, "allWinDrawTimeout");
            sEventMap.put(261L, "screenFrozen");
            sEventMap.put(262L, "winStateTimeout");
            sEventMap.put(513L, "pwkLightUpMonitor");
            sEventMap.put(514L, "pwkShutdownMonitor");
            sEventMap.put(515L, "pSensorNear");
            sEventMap.put(516L, "pSensorFar");
            sEventMap.put(769L, "ssHalfWatchdog");
            sEventMap.put(770L, "frameworkBlock");
            sEventMap.put(1025L, "sfHangWarning");
            sEventMap.put(1026L, "sfHang");
            sEventMap.put(1041L, "hecatePixel");
            sEventMap.put(1042L, "hecateVisiblerect");
            sEventMap.put(1281L, "hungtask");
            sEventMap.put(1283L, "initHung");
            sEventMap.put(1537L, "launcherCrash");
            sEventMap.put(1538L, "launcherAnr");
            sEventMap.put(1793L, "systemuiCrash");
            sEventMap.put(1794L, "systemuiAnr");
            sEventMap.put(1795L, "statusBarUiTimeout");
            sEventMap.put(1796L, "unlockUiTimeout");
            sEventMap.put(1797L, "unlockHung");
            sEventMap.put(2049L, "ptrTimeoutHang");
            sEventMap.put(2050L, "ptrTimeoutBlackscreen");
            sEventMap.put(2051L, "fdleak");
            sEventMap.put(2052L, "reboot");
            sEventMap.put(2066L, "hardwareError");
            sEventMap.put(3841L, "pwkPanic");
            sEventMap.put(3842L, "homekeyPanic");
            sEventMap.put(3843L, "backkeyPanic");
            sEventMap.put(3844L, "pwkLongpress");
            sEventMap.put(3845L, "touchpanelPanic");
            sEventMap.put(3585L, "triggerErrorUpload");
            sEventMap.put(3586L, "kpdpwrResinBark");
            sEventMap.put(268435457L, "recoverAppBootTimeout");
            sEventMap.put(268435969L, "recoverPwkSystemMonitor");
            sEventMap.put(268435970L, "recoverPwkKernelMonitor");
            sEventMap.put(4294967295L, "invalidEvent");
        }

        public static Map<Long, String> createEventIdMap() {
            return sEventMap;
        }
    }
}

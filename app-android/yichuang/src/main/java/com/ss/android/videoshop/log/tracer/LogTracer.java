package com.ss.android.videoshop.log.tracer;

import android.text.TextUtils;
import android.util.Pair;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoLogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum LogTracer {
    INS;

    private static final String TAG = "LogTracer";
    private Map<PlayEntity, LinkedList<Trace>> traceMap = new HashMap();
    private int maxTraceCount = 100;

    LogTracer() {
    }

    public static LogTracer valueOf(String str) {
        return (LogTracer) ZeusTransformUtils.preCheckCast(Enum.valueOf(LogTracer.class, str), LogTracer.class, "com.byted.broadcast.lite");
    }

    public void addTrace(PlayEntity playEntity, Trace trace) {
        if (playEntity == null || trace == null) {
            return;
        }
        LinkedList linkedList = (LinkedList) ZeusTransformUtils.preCheckCast(this.traceMap.get(playEntity), LinkedList.class, "com.byted.broadcast.lite");
        if (linkedList == null) {
            LinkedList<Trace> linkedList2 = new LinkedList<>();
            this.traceMap.put(playEntity, linkedList2);
            linkedList2.add(trace);
            VideoLogger.d(TAG, "addTrace title:" + playEntity.getTitle() + " trace:" + trace.getId() + " map.size:" + this.traceMap.size());
            return;
        }
        if (this.maxTraceCount < linkedList.size()) {
            linkedList.removeFirst();
            linkedList.add(trace);
        } else {
            linkedList.add(trace);
        }
    }

    public void setMaxTraceCount(int i) {
        this.maxTraceCount = i;
    }

    public List<Trace> removeTraceList(PlayEntity playEntity) {
        List<Trace> list = (List) ZeusTransformUtils.preCheckCast(this.traceMap.remove(playEntity), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            VideoLogger.d(TAG, "removeTraceList title:" + playEntity.getTitle() + " map.size:" + this.traceMap.size());
        }
        return list;
    }

    public JSONObject getTracesJson(PlayEntity playEntity) {
        JSONObject jSONObject = new JSONObject();
        Pair<String, String> videoSourceKey = getVideoSourceKey(playEntity);
        if (videoSourceKey != null) {
            try {
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(videoSourceKey.first, String.class, "com.byted.broadcast.lite"), videoSourceKey.second);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return getTracesJson(jSONObject, removeTraceList(playEntity));
    }

    private JSONObject getTracesJson(JSONObject jSONObject, List<Trace> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject;
        if (list2.isEmpty()) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject2 = new JSONObject();
        }
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Trace trace = (Trace) ZeusTransformUtils.preCheckCast(it.next(), Trace.class, "com.byted.broadcast.lite");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("pathId", trace.getPathId());
                jSONObject3.put("id", trace.getId());
                jSONObject3.put("timestamp", trace.getTimeStamp());
                jSONObject3.put("level", trace.getLevel());
                jSONObject3.put("errCode", trace.getErrorCode());
                Map<String, String> data = trace.getData();
                if (data != null && !data.isEmpty()) {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator<Map.Entry<String, String>> it2 = data.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
                        jSONArray2.put(jSONObject4);
                    }
                    jSONObject3.put("data", jSONArray2);
                }
                jSONArray.put(jSONObject3);
            }
            jSONObject2.put("traces", jSONArray);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject2;
    }

    private JSONObject getTracesJson(List<Trace> list) {
        return getTracesJson(new JSONObject(), (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    private Pair<String, String> getVideoSourceKey(PlayEntity playEntity) {
        if (playEntity == null) {
            return null;
        }
        if (playEntity.getVideoModel() != null) {
            return new Pair<>("video_model", playEntity.getVideoId());
        }
        if (!TextUtils.isEmpty(playEntity.getLocalUrl())) {
            return new Pair<>("local_url", playEntity.getLocalUrl());
        }
        if (!TextUtils.isEmpty(playEntity.getVideoUrl())) {
            return new Pair<>("video_url", playEntity.getVideoUrl());
        }
        if (playEntity.getLocalVideoSource() != null) {
            return new Pair<>("local_video_source", playEntity.getLocalVideoSource().toString());
        }
        return new Pair<>("vid", playEntity.getVideoId());
    }
}

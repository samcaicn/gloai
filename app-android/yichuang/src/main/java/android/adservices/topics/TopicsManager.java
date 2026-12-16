package android.adservices.topics;

import android.adservices.common.AdServicesStatusUtils;
import android.adservices.common.CallerMetadata;
import android.adservices.common.SandboxedSdkContextUtils;
import android.adservices.topics.GetTopicsParam;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.IGetTopicsCallback;
import android.adservices.topics.ITopicsService;
import android.adservices.topics.TopicsManager;
import android.app.sdksandbox.SandboxedSdkContext;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.OutcomeReceiver;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.android.adservices.AdServicesCommon;
import com.android.adservices.LoggerFactory;
import com.android.adservices.ServiceBinder;
import com.android.adservices.shared.common.exception.ServiceUnavailableException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class TopicsManager {
    static final String EMPTY_SDK = "";
    static final boolean RECORD_OBSERVATION_DEFAULT = true;
    public static final String TOPICS_SERVICE = "topics_service";
    private static final LoggerFactory.Logger sLogger = LoggerFactory.getTopicsLogger();
    private Context mContext;
    private ServiceBinder<ITopicsService> mServiceBinder;

    public static TopicsManager get(Context context) {
        if (Build.VERSION.SDK_INT < 31) {
            throw new ServiceUnavailableException(AdServicesStatusUtils.SERVICE_UNAVAILABLE_ERROR_MESSAGE);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return (TopicsManager) context.getSystemService(TopicsManager.class);
        }
        return new TopicsManager(context);
    }

    public TopicsManager(Context context) {
        if (Build.VERSION.SDK_INT < 31) {
            throw new ServiceUnavailableException(AdServicesStatusUtils.SERVICE_UNAVAILABLE_ERROR_MESSAGE);
        }
        initialize(context);
    }

    public TopicsManager initialize(Context context) {
        this.mContext = context;
        this.mServiceBinder = ServiceBinder.getServiceBinder(context, AdServicesCommon.ACTION_TOPICS_SERVICE, new Function() { // from class: android.adservices.topics.TopicsManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ITopicsService.Stub.asInterface((IBinder) obj);
            }
        });
        return this;
    }

    private ITopicsService getService() {
        ITopicsService service = this.mServiceBinder.getService();
        if (service == null) {
            throw new ServiceUnavailableException(AdServicesStatusUtils.SERVICE_UNAVAILABLE_ERROR_MESSAGE);
        }
        return service;
    }

    public void getTopics(GetTopicsRequest getTopicsRequest, Executor executor, OutcomeReceiver<GetTopicsResponse, Exception> callback) {
        String appPackageName;
        Objects.requireNonNull(getTopicsRequest);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        CallerMetadata callerMetadata = new CallerMetadata.Builder().setBinderElapsedTimestamp(SystemClock.elapsedRealtime()).build();
        ITopicsService service = getService();
        String sdkName = getTopicsRequest.getAdsSdkName();
        String sdkPackageName = EMPTY_SDK;
        SandboxedSdkContext sandboxedSdkContext = SandboxedSdkContextUtils.getAsSandboxedSdkContext(this.mContext);
        if (sandboxedSdkContext != null) {
            sdkPackageName = sandboxedSdkContext.getSdkPackageName();
            appPackageName = sandboxedSdkContext.getClientPackageName();
            if (!TextUtils.isEmpty(sdkName)) {
                throw new IllegalArgumentException("When calling Topics API from Sandbox, caller should not set Ads Sdk Name");
            }
            String sdkNameFromSandboxedContext = sandboxedSdkContext.getSdkName();
            if (sdkNameFromSandboxedContext == null || sdkNameFromSandboxedContext.isEmpty()) {
                throw new IllegalArgumentException("Sdk Name From SandboxedSdkContext should not be null or empty");
            }
            sdkName = sdkNameFromSandboxedContext;
        } else {
            if (sdkName == null) {
                sdkName = EMPTY_SDK;
            }
            appPackageName = this.mContext.getPackageName();
        }
        try {
            service.getTopics(new GetTopicsParam.Builder().setAppPackageName(appPackageName).setSdkName(sdkName).setSdkPackageName(sdkPackageName).setShouldRecordObservation(getTopicsRequest.shouldRecordObservation()).build(), callerMetadata, new AnonymousClass1(executor, callback));
        } catch (RemoteException e) {
            sLogger.e(e, "RemoteException");
            callback.onError(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.adservices.topics.TopicsManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public class AnonymousClass1 extends IGetTopicsCallback.Stub {
        final /* synthetic */ OutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass1(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$callback = outcomeReceiver;
        }

        @Override // android.adservices.topics.IGetTopicsCallback
        public void onResult(final GetTopicsResult resultParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.topics.TopicsManager$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    TopicsManager.AnonymousClass1.this.lambda$onResult$0(resultParcel, outcomeReceiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onResult$0(GetTopicsResult resultParcel, OutcomeReceiver callback) {
            if (resultParcel.isSuccess()) {
                callback.onResult(TopicsManager.this.buildGetTopicsResponse(resultParcel));
            } else {
                callback.onError(AdServicesStatusUtils.asException(resultParcel));
            }
        }

        @Override // android.adservices.topics.IGetTopicsCallback
        public void onFailure(final int resultCode) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.topics.TopicsManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(resultCode));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GetTopicsResponse buildGetTopicsResponse(GetTopicsResult resultParcel) {
        return new GetTopicsResponse.Builder(getTopicList(resultParcel), getEncryptedTopicList(resultParcel)).build();
    }

    private List<Topic> getTopicList(GetTopicsResult resultParcel) {
        List<Long> taxonomyVersionsList = resultParcel.getTaxonomyVersions();
        List<Long> modelVersionsList = resultParcel.getModelVersions();
        List<Integer> topicsCodeList = resultParcel.getTopics();
        List<Topic> topicList = new ArrayList<>();
        int size = taxonomyVersionsList.size();
        for (int i = 0; i < size; i++) {
            Topic topic = new Topic(taxonomyVersionsList.get(i).longValue(), modelVersionsList.get(i).longValue(), topicsCodeList.get(i).intValue());
            topicList.add(topic);
        }
        return topicList;
    }

    private List<EncryptedTopic> getEncryptedTopicList(GetTopicsResult resultParcel) {
        List<EncryptedTopic> encryptedTopicList = new ArrayList<>();
        List<byte[]> encryptedTopics = resultParcel.getEncryptedTopics();
        List<String> encryptionKeys = resultParcel.getEncryptionKeys();
        List<byte[]> encapsulatedKeys = resultParcel.getEncapsulatedKeys();
        int size = encryptedTopics.size();
        for (int i = 0; i < size; i++) {
            EncryptedTopic encryptedTopic = new EncryptedTopic(encryptedTopics.get(i), encryptionKeys.get(i), encapsulatedKeys.get(i));
            encryptedTopicList.add(encryptedTopic);
        }
        return encryptedTopicList;
    }

    public void unbindFromService() {
        this.mServiceBinder.unbindFromService();
    }
}

package com.bytedance.ies.xelement.bytedlottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.CompositionReadyListener;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.ImageAssetDelegateAsync;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieCallback;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.airbnb.lottie.LottieResult;
import com.airbnb.lottie.PerformanceTracker;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceFrom;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.facebook.imagepipeline.common.Priority;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.w;
import kotlin.u;

/* compiled from: LynxBytedLottieView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0019\u0018\u0000  \u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\b\u009f\u0001 \u0001¡\u0001¢\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u00106\u001a\u000207H\u0002J\b\u00108\u001a\u000207H\u0002J\u0012\u00109\u001a\u00020:2\b\u0010\u0004\u001a\u0004\u0018\u00010;H\u0014J\b\u0010<\u001a\u000207H\u0016J\u0014\u0010=\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\"\u0010A\u001a\u0002072\b\u0010?\u001a\u0004\u0018\u00010@2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0CH\u0016J&\u0010D\u001a\u0002072\u0006\u0010E\u001a\u00020\u00112\u0006\u0010F\u001a\u00020)2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00070CH\u0002J4\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020I0H2\u0006\u0010J\u001a\u00020\u00192\u0006\u0010K\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u00192\u0006\u0010M\u001a\u00020\u0007H\u0002J\u0018\u0010N\u001a\u0002072\u0006\u0010O\u001a\u00020)2\u0006\u0010B\u001a\u00020PH\u0007J$\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020I0H2\u0006\u0010R\u001a\u00020\u00192\u0006\u0010S\u001a\u00020\u0007H\u0002J\"\u0010T\u001a\u0002072\u0006\u0010S\u001a\u00020\u00072\u0006\u0010U\u001a\u00020\u00072\b\b\u0002\u0010V\u001a\u00020\u0019H\u0002J\u0018\u0010W\u001a\u0002072\u0006\u0010O\u001a\u00020)2\u0006\u0010B\u001a\u00020PH\u0007J\u0012\u0010X\u001a\u0002072\b\u0010Y\u001a\u0004\u0018\u00010\u0007H\u0002J\u0018\u0010Z\u001a\u0002072\u0006\u0010O\u001a\u00020)2\u0006\u0010B\u001a\u00020PH\u0007J\u0010\u0010[\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0007H\u0002J\b\u0010\\\u001a\u000207H\u0016J\u0018\u0010]\u001a\u0002072\u0006\u0010O\u001a\u00020)2\u0006\u0010B\u001a\u00020PH\u0007J\u0018\u0010^\u001a\u0002072\u0006\u0010O\u001a\u00020)2\u0006\u0010B\u001a\u00020PH\u0007J\b\u0010_\u001a\u000207H\u0002J\u0010\u0010`\u001a\u00020\u00072\u0006\u0010a\u001a\u00020\u0007H\u0002J \u0010b\u001a\u0002072\u0006\u0010c\u001a\u00020\u00072\u0006\u0010?\u001a\u00020@2\u0006\u0010B\u001a\u00020dH\u0007J(\u0010b\u001a\u0002072\u0006\u0010c\u001a\u00020\u00072\u0006\u0010e\u001a\u00020\u00072\u0006\u0010?\u001a\u00020@2\u0006\u0010B\u001a\u00020dH\u0007J\u0018\u0010f\u001a\u0002072\u0006\u0010O\u001a\u00020)2\u0006\u0010B\u001a\u00020PH\u0007J6\u0010g\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010,2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020>0,2\u0006\u0010i\u001a\u00020\u00192\u0006\u0010j\u001a\u00020\u00192\u0006\u0010U\u001a\u00020\u0007H\u0002J\u0018\u0010k\u001a\u0002072\u0006\u0010O\u001a\u00020)2\u0006\u0010B\u001a\u00020PH\u0007J$\u0010l\u001a\u0002072\u0006\u0010m\u001a\u00020\u00072\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020I0HH\u0002J$\u0010n\u001a\u0002072\u0006\u0010m\u001a\u00020\u00072\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020I0HH\u0002J\u0010\u0010o\u001a\u0002072\u0006\u0010p\u001a\u00020\u000fH\u0007J\u0010\u0010q\u001a\u0002072\u0006\u0010r\u001a\u00020\u0007H\u0007J\u0010\u0010s\u001a\u0002072\u0006\u0010t\u001a\u00020\u0019H\u0007J\u0010\u0010u\u001a\u0002072\u0006\u0010t\u001a\u00020\u0019H\u0007J\u001e\u0010v\u001a\u0002072\u0014\u0010w\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020x\u0018\u00010HH\u0016J\u0010\u0010y\u001a\u0002072\u0006\u0010z\u001a\u00020\u000fH\u0007J\u0012\u0010{\u001a\u0002072\b\u0010|\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010}\u001a\u0002072\u0006\u0010p\u001a\u00020\u000fH\u0007J\u0010\u0010~\u001a\u0002072\u0006\u0010\u007f\u001a\u00020\u000fH\u0007J\u0012\u0010\u0080\u0001\u001a\u0002072\u0007\u0010\u0081\u0001\u001a\u00020\u0019H\u0007J\u0012\u0010\u0082\u0001\u001a\u0002072\u0007\u0010\u0083\u0001\u001a\u00020\u0007H\u0007J\u0012\u0010\u0084\u0001\u001a\u0002072\u0007\u0010\u0085\u0001\u001a\u00020\u000fH\u0007J\u0012\u0010\u0086\u0001\u001a\u0002072\u0007\u0010\u0087\u0001\u001a\u00020\u0007H\u0007J\u0013\u0010\u0088\u0001\u001a\u0002072\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001H\u0007J\u0011\u0010\u008b\u0001\u001a\u0002072\u0006\u0010\u007f\u001a\u00020\u0019H\u0007J\u0016\u0010\u008c\u0001\u001a\u0002072\r\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020#0\"J\u0012\u0010\u008e\u0001\u001a\u0002072\u0007\u0010\u008f\u0001\u001a\u00020\u000fH\u0007J\u0013\u0010\u0090\u0001\u001a\u0002072\b\u0010\u0091\u0001\u001a\u00030\u008a\u0001H\u0007J\u0013\u0010\u0092\u0001\u001a\u0002072\b\u0010Y\u001a\u0004\u0018\u00010\u0007H\u0007J\u0013\u0010\u0093\u0001\u001a\u0002072\b\u0010Y\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u0094\u0001\u001a\u0002072\u0007\u0010\u0095\u0001\u001a\u00020)H\u0007J\u0012\u0010\u0096\u0001\u001a\u0002072\u0007\u0010\u0097\u0001\u001a\u00020\u0007H\u0002J\u0012\u0010\u0098\u0001\u001a\u0002072\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0007J\u0012\u0010\u009a\u0001\u001a\u0002072\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0007J\u0019\u0010\u009b\u0001\u001a\u0002072\u0006\u0010O\u001a\u00020)2\u0006\u0010B\u001a\u00020PH\u0007J\t\u0010\u009c\u0001\u001a\u000207H\u0002J\u001b\u0010\u009d\u0001\u001a\u0002072\u0006\u0010O\u001a\u00020)2\b\u0010B\u001a\u0004\u0018\u00010PH\u0007J\u001b\u0010\u009e\u0001\u001a\u0002072\u0006\u0010O\u001a\u00020)2\b\u0010B\u001a\u0004\u0018\u00010PH\u0007R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010*\u001a\u001e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010,0+j\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010,`-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00100\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u001903X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u001903X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006£\u0001"}, d2 = {"Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView;", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/airbnb/lottie/ImageAssetDelegateAsync;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "vid", "", "(Lcom/lynx/tasm/behavior/LynxContext;Ljava/lang/String;)V", "bid", "compositionReadyListener", "Lcom/airbnb/lottie/CompositionReadyListener;", "fpsMeter", "Lcom/bytedance/ies/xelement/bytedlottie/FpsMeter;", "isDestroyed", "", "lottieComposition", "Lcom/airbnb/lottie/LottieComposition;", "lottieMonitor", "Lcom/bytedance/ies/xelement/bytedlottie/LottiePerfMonitor;", "lottieUrl", "mAnimationUUID", "mAutoPlay", "mCancelPlay", "mCurrFrame", "", "mCurrLoop", "mEndFrame", "mIsEnableAnimationUpdater", "mIsFetchImagesSuccess", "mIsOnlyLocal", "mIsResourceFromLocal", "mKeepLastFrame", "mResourceLoader", "Lcom/bytedance/ies/xelement/api/IXResourceLoader;", "Lcom/bytedance/ies/xelement/api/XResourceLoadInfo;", "mSetPlay", "mSrcDir", "mStartFrame", "mTotalFrame", "polyfillMap", "Lcom/lynx/react/bridge/ReadableMap;", "refList", "Ljava/util/ArrayList;", "Lcom/facebook/common/references/CloseableReference;", "Lkotlin/collections/ArrayList;", "resourceFrom", "Lcom/bytedance/ies/xelement/api/XResourceFrom;", "supportedEvents", "", "trackedFramesArray", "", "trackedFramesSentArray", "useResourceImg", "clearLottieStatus", "", "closeRef", "createView", "Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieAnimationView;", "Landroid/content/Context;", "destroy", "fetchBitmap", "Landroid/graphics/Bitmap;", "asset", "Lcom/airbnb/lottie/LottieImageAsset;", "fetchBitmapAsync", "callback", "Lcom/airbnb/lottie/LottieCallback;", "fetchPolyfillBitmap", "composition", "map", "getAnimationEventParams", "", "", "currFrame", "totalFrame", "currLoop", "animationID", "getDuration", Api.COL_PARAM, "Lcom/lynx/react/bridge/Callback;", "getLottieErrorEventParams", "code", "msg", "handleErrorMsg", "resourceUrl", "errorType", "isAnimating", "legacySetSrc", "src", "listenAnimationUpdate", "loadLottie", "onPropsUpdated", "pause", "play", "polyfillComposition", "redirectImage", "filePath", "requestBitmapSync", "url", "Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$BitmapLoadCallback;", "id", "resume", "scaleBitmap", "ref", "width", "height", "seek", "sendEvent", Api.KEY_V1, "sendLottieEvent", "setAutoPlay", "enable", "setBID", "businessID", "setEndFrame", "endFrame", "setEndFrame2", "setEvents", EventForwardLoader.KEY_EVENT_FORWARD_EVENTS, "Lcom/lynx/tasm/event/EventsListener;", "setIgnoreAttachStatus", "ignore", "setJson", "json", "setKeepLastFrame", "setLoop", "loop", "setLoopCount", "loopCount", "setObjectFit", "objectFit", "setOnlyLocal", "isOnlyLocal", "setPlayStatus", "status", "setProgress", "progress", "", "setRepeat", "setResourceLoader", "loader", "setReverseMode", "isAutoReverse", "setSpeed", "speed", "setSrc", "setSrcFormat", "setSrcPolyfill", "readableMap", "setSrcUrl", "directUrl", "setStartFrame", "startFrame", "setStartFrame2", "stop", "stopLottie", "subscribeUpdateEvent", "unsubscribeUpdateEvent", "BitmapLoadCallback", "Companion", "InnerCompositionReadyListener", "InnerLottieDownloadListener", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxBytedLottieView extends LynxUI<LottieAnimationView> implements ImageAssetDelegateAsync {
    public static final b a = new b(null);
    private int A;
    private int B;
    private boolean C;
    private volatile boolean D;
    private CompositionReadyListener E;
    private boolean b;
    private boolean c;
    private boolean d;
    private Set<String> e;
    private int f;
    private int g;
    private int h;
    private boolean i;
    private String j;
    private String k;
    private XResourceFrom l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private String q;
    private ReadableMap r;
    private IXResourceLoader<XResourceLoadInfo> s;
    private final List<Integer> t;
    private final List<Integer> u;
    private final LottiePerfMonitor v;
    private LottieComposition w;
    private FpsMeter x;
    private String y;
    private ArrayList<com.facebook.common.g.a<?>> z;

    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$BitmapLoadCallback;", "", "onFailed", "", "id", "", "onSuccess", "bitmap", "Landroid/graphics/Bitmap;", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(Bitmap bitmap, String str);

        void a(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/ies/xelement/api/XResourceLoadInfo;", "invoke", "com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$loadLottie$1$1$1", "com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class k extends kotlin.jvm.internal.m implements Function1<XResourceLoadInfo, ab> {
        final /* synthetic */ String a;
        final /* synthetic */ IXResourceLoader b;
        final /* synthetic */ LynxBytedLottieView c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, IXResourceLoader iXResourceLoader, LynxBytedLottieView lynxBytedLottieView, String str2) {
            super(1);
            IXResourceLoader iXResourceLoader2 = (IXResourceLoader) ZeusTransformUtils.wrapperContextForParams(iXResourceLoader, IXResourceLoader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = str;
            this.b = iXResourceLoader2;
            this.c = lynxBytedLottieView;
            this.d = str2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((XResourceLoadInfo) ZeusTransformUtils.preCheckCast(obj, XResourceLoadInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(XResourceLoadInfo xResourceLoadInfo) {
            kotlin.jvm.internal.l.d(xResourceLoadInfo, "it");
            this.c.c(this.a);
            this.c.m = true;
            this.c.l = xResourceLoadInfo.getResourceFrom();
            XResourceFrom resourceFrom = xResourceLoadInfo.getResourceFrom();
            if (resourceFrom == null) {
                return;
            }
            int i = com.bytedance.ies.xelement.bytedlottie.d.a[resourceFrom.ordinal()];
            if (i == 1) {
                LLog.c("byted-lottie", "load resource success from builtin: " + xResourceLoadInfo.getResourcePath());
                String resourcePath = xResourceLoadInfo.getResourcePath();
                if (resourcePath != null) {
                    this.c.c(resourcePath);
                    this.c.p = true;
                    LottieCompositionFactory.fromJsonAssetAsync((Context) ZeusTransformUtils.preCheckCast((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), resourcePath, (String) null, (ImageAssetDelegateAsync) ZeusTransformUtils.preCheckCast(this.c, ImageAssetDelegateAsync.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.c.E);
                    return;
                }
                return;
            }
            if (i == 2) {
                LLog.c("byted-lottie", "load resource success from gecko: " + xResourceLoadInfo.getResourcePath());
                String resourcePath2 = xResourceLoadInfo.getResourcePath();
                if (resourcePath2 != null) {
                    this.c.c(resourcePath2);
                    this.c.p = true;
                    LottieCompositionFactory.fromJsonFileAsync(resourcePath2, (String) null, (ImageAssetDelegateAsync) ZeusTransformUtils.preCheckCast(this.c, ImageAssetDelegateAsync.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.c.E);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
            LLog.c("byted-lottie", "load resource success from gecko: " + xResourceLoadInfo.getResourcePath());
            String resourcePath3 = xResourceLoadInfo.getResourcePath();
            if (resourcePath3 != null) {
                this.c.p = false;
                LottieCompositionFactory.fromJsonFileAsync(resourcePath3, (String) null, (ImageAssetDelegateAsync) ZeusTransformUtils.preCheckCast(this.c, ImageAssetDelegateAsync.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.c.E);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "throwable", "", "isDebug", "", "invoke", "com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$loadLottie$1$1$2", "com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$$special$$inlined$let$lambda$2"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class l extends kotlin.jvm.internal.m implements Function2<Throwable, Boolean, ab> {
        final /* synthetic */ IXResourceLoader a;
        final /* synthetic */ LynxBytedLottieView b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(IXResourceLoader iXResourceLoader, LynxBytedLottieView lynxBytedLottieView, String str) {
            super(2);
            this.a = (IXResourceLoader) ZeusTransformUtils.wrapperContextForParams(iXResourceLoader, IXResourceLoader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = lynxBytedLottieView;
            this.c = str;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ((Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
            return ab.a;
        }

        public final void a(Throwable th, boolean z) {
            kotlin.jvm.internal.l.d(th, "throwable");
            String str = "request resource failed, errorMsg is \n " + String.valueOf(th.getMessage());
            if (this.b.C) {
                LynxBytedLottieView lynxBytedLottieView = this.b;
                String str2 = lynxBytedLottieView.k;
                lynxBytedLottieView.a(str, str2 != null ? str2 : "", 4);
            } else {
                if (z) {
                    this.b.b(this.c);
                    return;
                }
                LynxBytedLottieView lynxBytedLottieView2 = this.b;
                String str3 = lynxBytedLottieView2.k;
                LynxBytedLottieView.a(lynxBytedLottieView2, str, str3 != null ? str3 : "", 0, 4, null);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxBytedLottieView(com.lynx.tasm.behavior.j r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.lynx.tasm.behavior.j r4 = (com.lynx.tasm.behavior.j) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "vid"
            kotlin.jvm.internal.l.d(r5, r0)
            r3.<init>(r4)
            r4 = 1
            r3.b = r4
            r3.c = r4
            r0 = -1
            r3.g = r0
            r3.n = r4
            r3.o = r4
            java.lang.String r4 = ""
            r3.q = r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.List> r2 = java.util.List.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.util.List r0 = (java.util.List) r0
            r3.t = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.List> r2 = java.util.List.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.util.List r0 = (java.util.List) r0
            r3.u = r0
            com.bytedance.ies.xelement.bytedlottie.b r0 = new com.bytedance.ies.xelement.bytedlottie.b
            r0.<init>(r5)
            r3.v = r0
            com.bytedance.ies.xelement.bytedlottie.a r5 = new com.bytedance.ies.xelement.bytedlottie.a
            r5.<init>()
            r3.x = r5
            r3.y = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.z = r4
            r4 = 2147483647(0x7fffffff, float:NaN)
            r3.B = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.<init>(com.lynx.tasm.behavior.j, java.lang.String):void");
    }

    public /* synthetic */ LynxBytedLottieView(com.lynx.tasm.behavior.j jVar, String str, int i2, kotlin.jvm.internal.g gVar) {
        this((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 2) != 0 ? "" : str);
    }

    public static final /* synthetic */ void a(LynxBytedLottieView lynxBytedLottieView, String str, Map map) {
        lynxBytedLottieView.a(str, (Map<String, Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static final /* synthetic */ LottieAnimationView b(LynxBytedLottieView lynxBytedLottieView) {
        return (LottieAnimationView) ZeusTransformUtils.preCheckCast(lynxBytedLottieView.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static final /* synthetic */ void b(LynxBytedLottieView lynxBytedLottieView, String str, Map map) {
        lynxBytedLottieView.b(str, (Map<String, Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ LottieAnimationView createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class r<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(t, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()), Comparable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(t2, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()), Comparable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$Companion;", "", "()V", "BIND_CANCEL", "", "BIND_COMPLETION", "BIND_ERROR", "BIND_READY", "BIND_REPEAT", "BIND_START", "BIND_UPDATE", "KEY_ANIMATION_ID", "KEY_CODE", "KEY_CURR_FRAME", "KEY_LOOP_INDEX", "KEY_MSG", "KEY_TOTAL_FRAME", "LOCAL_RESOURCE_NOT_FOUND", "", "LOTTIE_VIEW_LABEL", "ONLY_LOCAL_TAG", "RECREATE_BITMAP_FAILED", "RESOURCE_NOT_FOUNT", "SCALE_IMAGE_FAILED", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$InnerCompositionReadyListener;", "Lcom/airbnb/lottie/CompositionReadyListener;", "lottie", "", "(Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView;Ljava/lang/String;)V", "onCompositionFailed", "", "msg", "onCompositionReady", "composition", "Lcom/airbnb/lottie/LottieComposition;", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class c implements CompositionReadyListener {
        private final String b;

        public c(String str) {
            this.b = str;
        }

        public void onCompositionFailed(String msg) {
            kotlin.jvm.internal.l.d(msg, "msg");
            String str = this.b;
            if (str != null && kotlin.jvm.internal.l.a(str, LynxBytedLottieView.this.k) && (!kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(msg, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)))) {
                LynxBytedLottieView lynxBytedLottieView = LynxBytedLottieView.this;
                String str2 = lynxBytedLottieView.k;
                if (str2 == null) {
                    str2 = "";
                }
                lynxBytedLottieView.a(msg, str2, 1);
            }
        }

        public void onCompositionReady(LottieComposition composition) {
            kotlin.jvm.internal.l.d(composition, "composition");
            String str = this.b;
            if (str == null || !kotlin.jvm.internal.l.a(str, LynxBytedLottieView.this.k)) {
                return;
            }
            com.lynx.tasm.utils.k.a((Runnable) ZeusTransformUtils.preCheckCast(new a(composition), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* compiled from: LynxBytedLottieView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$InnerCompositionReadyListener$onCompositionReady$1$1"}, k = 3, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class a implements Runnable {
            final /* synthetic */ LottieComposition b;

            a(LottieComposition lottieComposition) {
                this.b = lottieComposition;
            }

            @Override // java.lang.Runnable
            public final void run() {
                LynxBytedLottieView.b(LynxBytedLottieView.this).setComposition(this.b);
            }
        }
    }

    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00030\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$InnerLottieDownloadListener;", "Lcom/ss/android/socialbase/downloader/depend/AbsDownloadListener;", "view", "Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView;", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "(Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView;Landroid/net/Uri;)V", "weakView", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "onFailed", "", "entity", "Lcom/ss/android/socialbase/downloader/model/DownloadInfo;", "e", "Lcom/ss/android/socialbase/downloader/exception/BaseException;", "onSuccessed", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends AbsDownloadListener {
        private final WeakReference<LynxBytedLottieView> a;
        private final Uri b;

        public d(LynxBytedLottieView lynxBytedLottieView, Uri uri) {
            kotlin.jvm.internal.l.d(lynxBytedLottieView, "view");
            kotlin.jvm.internal.l.d(uri, AppConstants.BUNDLE_URI);
            this.b = uri;
            this.a = new WeakReference<>(lynxBytedLottieView);
        }

        public void onSuccessed(DownloadInfo entity) {
            LynxBytedLottieView lynxBytedLottieView = (LynxBytedLottieView) ZeusTransformUtils.preCheckCast(this.a.get(), LynxBytedLottieView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBytedLottieView != null) {
                String uuid = UUID.randomUUID().toString();
                kotlin.jvm.internal.l.b(uuid, "UUID.randomUUID().toString()");
                lynxBytedLottieView.q = uuid;
                StringBuilder sb = new StringBuilder();
                kotlin.jvm.internal.l.b(lynxBytedLottieView, "view");
                com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxBytedLottieView.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(jVar, "view.lynxContext");
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(context, "view.lynxContext.applicationContext");
                File cacheDir = context.getCacheDir();
                kotlin.jvm.internal.l.b(cacheDir, "view.lynxContext.applicationContext.cacheDir");
                sb.append(cacheDir.getAbsolutePath());
                sb.append('/');
                sb.append(this.b.getLastPathSegment());
                LottieCompositionFactory.fromJsonFileAsync(sb.toString(), (String) null, (ImageAssetDelegateAsync) ZeusTransformUtils.preCheckCast(lynxBytedLottieView, ImageAssetDelegateAsync.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lynxBytedLottieView.E);
            }
        }

        public void onFailed(DownloadInfo entity, BaseException e) {
            LynxBytedLottieView lynxBytedLottieView = (LynxBytedLottieView) ZeusTransformUtils.preCheckCast(this.a.get(), LynxBytedLottieView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBytedLottieView != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("byted-lottie setSrc Failed, directUrl is ");
                sb.append(this.b.getPath());
                sb.append(", ");
                sb.append("error msg is ");
                sb.append(e != null ? e.getErrorMessage() : null);
                String sb2 = sb.toString();
                String str = lynxBytedLottieView.k;
                if (str == null) {
                    str = "";
                }
                LynxBytedLottieView.a(lynxBytedLottieView, sb2, str, 0, 4, null);
                kotlin.jvm.internal.l.b(lynxBytedLottieView, "view");
                ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxBytedLottieView.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(lynxBytedLottieView.k, "lottie", sb2);
            }
        }
    }

    public LynxBytedLottieAnimationView a(Context context) {
        LynxBytedLottieAnimationView lynxBytedLottieAnimationView = new LynxBytedLottieAnimationView((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (Build.VERSION.SDK_INT > 19) {
            lynxBytedLottieAnimationView.useHardwareAcceleration(true);
            lynxBytedLottieAnimationView.enableMergePathsForKitKatAndAbove(true);
        }
        lynxBytedLottieAnimationView.disableRecycleBitmap();
        lynxBytedLottieAnimationView.addAnimatorListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new e(), Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        lynxBytedLottieAnimationView.addLottieOnCompositionLoadedListener((LottieOnCompositionLoadedListener) ZeusTransformUtils.preCheckCast(new f(lynxBytedLottieAnimationView), LottieOnCompositionLoadedListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        lynxBytedLottieAnimationView.addAnimatorUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new g(), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return lynxBytedLottieAnimationView;
    }

    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$createView$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements Animator.AnimatorListener {
        e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            LynxBytedLottieView.this.h++;
            LynxBytedLottieView lynxBytedLottieView = LynxBytedLottieView.this;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(lynxBytedLottieView.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int frame = lottieAnimationView != null ? lottieAnimationView.getFrame() : 0;
            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(lottieAnimationView2, "view");
            LottieComposition composition = lottieAnimationView2.getComposition();
            LynxBytedLottieView.a(lynxBytedLottieView, "repeat", lynxBytedLottieView.a(frame, (int) (composition != null ? composition.getDurationFrames() : 0.0f), LynxBytedLottieView.this.h, LynxBytedLottieView.this.q));
            LottiePerfMonitor lottiePerfMonitor = LynxBytedLottieView.this.v;
            String str = LynxBytedLottieView.this.k;
            String str2 = LynxBytedLottieView.this.y;
            Float valueOf = Float.valueOf(LynxBytedLottieView.this.x.c());
            LottieComposition lottieComposition = LynxBytedLottieView.this.w;
            Float valueOf2 = lottieComposition != null ? Float.valueOf(lottieComposition.getFrameRate()) : null;
            LottieComposition lottieComposition2 = LynxBytedLottieView.this.w;
            Float valueOf3 = lottieComposition2 != null ? Float.valueOf(lottieComposition2.getDurationFrames()) : null;
            LottieComposition lottieComposition3 = LynxBytedLottieView.this.w;
            lottiePerfMonitor.a(str, str2, valueOf, valueOf2, valueOf3, lottieComposition3 != null ? Float.valueOf(lottieComposition3.getDuration()) : null, true);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            float minFrame;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lottieAnimationView != null) {
                if (LynxBytedLottieView.this.b) {
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    kotlin.jvm.internal.l.b(lottieAnimationView2, "view");
                    minFrame = lottieAnimationView2.getMaxFrame();
                } else {
                    LottieAnimationView lottieAnimationView3 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    kotlin.jvm.internal.l.b(lottieAnimationView3, "view");
                    minFrame = lottieAnimationView3.getMinFrame();
                }
                lottieAnimationView.setFrame((int) minFrame);
            }
            LynxBytedLottieView lynxBytedLottieView = LynxBytedLottieView.this;
            LottieAnimationView lottieAnimationView4 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(lynxBytedLottieView.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int frame = lottieAnimationView4 != null ? lottieAnimationView4.getFrame() : 0;
            LottieAnimationView lottieAnimationView5 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(lottieAnimationView5, "view");
            LottieComposition composition = lottieAnimationView5.getComposition();
            LynxBytedLottieView.a(lynxBytedLottieView, "completion", lynxBytedLottieView.a(frame, (int) (composition != null ? composition.getDurationFrames() : 0.0f), LynxBytedLottieView.this.h, LynxBytedLottieView.this.q));
            LottiePerfMonitor lottiePerfMonitor = LynxBytedLottieView.this.v;
            String str = LynxBytedLottieView.this.k;
            String str2 = LynxBytedLottieView.this.y;
            Float valueOf = Float.valueOf(LynxBytedLottieView.this.x.c());
            LottieComposition lottieComposition = LynxBytedLottieView.this.w;
            Float valueOf2 = lottieComposition != null ? Float.valueOf(lottieComposition.getFrameRate()) : null;
            LottieComposition lottieComposition2 = LynxBytedLottieView.this.w;
            Float valueOf3 = lottieComposition2 != null ? Float.valueOf(lottieComposition2.getDurationFrames()) : null;
            LottieComposition lottieComposition3 = LynxBytedLottieView.this.w;
            lottiePerfMonitor.a(str, str2, valueOf, valueOf2, valueOf3, lottieComposition3 != null ? Float.valueOf(lottieComposition3.getDuration()) : null, false);
            LynxBytedLottieView.this.u.clear();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            LottieComposition composition;
            LynxBytedLottieView lynxBytedLottieView = LynxBytedLottieView.this;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(lynxBytedLottieView.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int frame = lottieAnimationView != null ? lottieAnimationView.getFrame() : 0;
            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LynxBytedLottieView.a(lynxBytedLottieView, "cancel", lynxBytedLottieView.a(frame, (int) ((lottieAnimationView2 == null || (composition = lottieAnimationView2.getComposition()) == null) ? 0.0f : composition.getDurationFrames()), LynxBytedLottieView.this.h, LynxBytedLottieView.this.q));
            LynxBytedLottieView.this.u.clear();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            LottieComposition composition;
            LynxBytedLottieView.this.h = 0;
            LynxBytedLottieView lynxBytedLottieView = LynxBytedLottieView.this;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(lynxBytedLottieView.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int frame = lottieAnimationView != null ? lottieAnimationView.getFrame() : 0;
            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LynxBytedLottieView.a(lynxBytedLottieView, "start", lynxBytedLottieView.a(frame, (int) ((lottieAnimationView2 == null || (composition = lottieAnimationView2.getComposition()) == null) ? 0.0f : composition.getDurationFrames()), LynxBytedLottieView.this.h, LynxBytedLottieView.this.q));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "composition", "Lcom/airbnb/lottie/LottieComposition;", "kotlin.jvm.PlatformType", "onCompositionLoaded"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements LottieOnCompositionLoadedListener {
        final /* synthetic */ LynxBytedLottieAnimationView b;

        f(LynxBytedLottieAnimationView lynxBytedLottieAnimationView) {
            this.b = lynxBytedLottieAnimationView;
        }

        public final void onCompositionLoaded(LottieComposition lottieComposition) {
            int frame;
            LottieComposition composition;
            LottieComposition composition2;
            LynxBytedLottieView.this.w = lottieComposition;
            PerformanceTracker performanceTracker = this.b.getPerformanceTracker();
            if (performanceTracker != null) {
                performanceTracker.setOnlyEnabledRecord(true);
            }
            PerformanceTracker performanceTracker2 = this.b.getPerformanceTracker();
            if (performanceTracker2 != null) {
                performanceTracker2.addFrameListener((PerformanceTracker.FrameListener) ZeusTransformUtils.preCheckCast(new PerformanceTracker.FrameListener() { // from class: com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.f.1
                    public final void onFrameRendered(float f) {
                        LynxBytedLottieView.this.x.b();
                    }
                }, PerformanceTracker.FrameListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            kotlin.jvm.internal.l.b(lottieComposition, "composition");
            if (lottieComposition.isNeedPolyfill()) {
                LynxBytedLottieView.this.b();
                return;
            }
            float f = 0.0f;
            if (lottieComposition.isBitmapReady()) {
                LynxBytedLottieView lynxBytedLottieView = LynxBytedLottieView.this;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(lynxBytedLottieView.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                frame = lottieAnimationView != null ? lottieAnimationView.getFrame() : 0;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (lottieAnimationView2 != null && (composition2 = lottieAnimationView2.getComposition()) != null) {
                    f = composition2.getDurationFrames();
                }
                LynxBytedLottieView.a(lynxBytedLottieView, "ready", lynxBytedLottieView.a(frame, (int) f, LynxBytedLottieView.this.h, LynxBytedLottieView.this.q));
                LynxBytedLottieView.this.v.b(LynxBytedLottieView.this.k);
                if (LynxBytedLottieView.this.c && LynxBytedLottieView.this.o) {
                    ((LottieAnimationView) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).playAnimation();
                    return;
                }
                return;
            }
            LynxBytedLottieView lynxBytedLottieView2 = LynxBytedLottieView.this;
            LottieAnimationView lottieAnimationView3 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(lynxBytedLottieView2.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            frame = lottieAnimationView3 != null ? lottieAnimationView3.getFrame() : 0;
            LottieAnimationView lottieAnimationView4 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lottieAnimationView4 != null && (composition = lottieAnimationView4.getComposition()) != null) {
                f = composition.getDurationFrames();
            }
            LynxBytedLottieView.a(lynxBytedLottieView2, PlayerMonitorEvent.LEVEL_ERROR, lynxBytedLottieView2.a(frame, (int) f, LynxBytedLottieView.this.h, LynxBytedLottieView.this.q));
            LLog.e("byted-lottie", "lottieComposition Loaded, but bitmap is not ready, lottieUrl is " + LynxBytedLottieView.this.k + ", mSrcDir is " + LynxBytedLottieView.this.j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.getView(), LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(lottieAnimationView, "view");
            LottieComposition composition = lottieAnimationView.getComposition();
            if (composition != null) {
                kotlin.jvm.internal.l.b(valueAnimator, "animation");
                if (valueAnimator.getAnimatedValue() == null || !LynxBytedLottieView.this.n) {
                    return;
                }
                try {
                    LynxBytedLottieView lynxBytedLottieView = LynxBytedLottieView.this;
                    float startFrame = composition.getStartFrame();
                    float durationFrames = composition.getDurationFrames();
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    if (animatedValue != null) {
                        lynxBytedLottieView.f = kotlin.b.a.a(startFrame + (durationFrames * ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue()));
                        LynxBytedLottieView.this.g = (int) composition.getDurationFrames();
                        if (LynxBytedLottieView.this.u.size() >= LynxBytedLottieView.this.t.size() || (intValue = ((Number) ZeusTransformUtils.preCheckCast(LynxBytedLottieView.this.t.get(LynxBytedLottieView.this.u.size()), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()) > LynxBytedLottieView.this.f) {
                            return;
                        }
                        LynxBytedLottieView.this.u.add(Integer.valueOf(intValue));
                        LynxBytedLottieView lynxBytedLottieView2 = LynxBytedLottieView.this;
                        LynxBytedLottieView.a(lynxBytedLottieView2, "update", lynxBytedLottieView2.a(lynxBytedLottieView2.f, LynxBytedLottieView.this.g, LynxBytedLottieView.this.h, LynxBytedLottieView.this.q));
                        return;
                    }
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                } catch (Exception e) {
                    e.printStackTrace();
                    LLog.e("byted-lottie", e.toString());
                }
            }
        }
    }

    @LynxProp(name = "playstatus")
    public final void setPlayStatus(String status) {
        kotlin.jvm.internal.l.d(status, "status");
        if (kotlin.jvm.internal.l.a("play", status)) {
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).playAnimation();
            this.i = true;
            this.d = false;
        } else if (kotlin.jvm.internal.l.a("pause", status)) {
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).cancelAnimation();
            this.d = true;
        }
    }

    @LynxProp(name = "bid")
    public final void setBID(String businessID) {
        kotlin.jvm.internal.l.d(businessID, "businessID");
        this.y = businessID;
    }

    @LynxProp(defaultBoolean = true, name = "autoplay")
    public final void setAutoPlay(boolean enable) {
        this.c = enable;
        T t = this.mView;
        if (t == 0) {
            throw new u("null cannot be cast to non-null type com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieAnimationView");
        }
        ((LynxBytedLottieAnimationView) ZeusTransformUtils.preCheckCast(t, LynxBytedLottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMAutoPlay(enable);
    }

    @LynxProp(name = "speed")
    public final void setSpeed(float speed) {
        T t = this.mView;
        kotlin.jvm.internal.l.b(t, "mView");
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setSpeed(speed);
        this.b = speed >= ((float) 0);
    }

    @LynxProp(name = "progress")
    public final void setProgress(float progress) {
        if (progress >= 0 || progress <= 1) {
            T t = this.mView;
            kotlin.jvm.internal.l.b(t, "mView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setProgress(progress);
        }
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        ImageView.ScaleType scaleType;
        kotlin.jvm.internal.l.d(objectFit, "objectFit");
        int hashCode = objectFit.hashCode();
        if (hashCode == 94852023) {
            if (objectFit.equals(LynxVideoManagerLite.COVER)) {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            }
            scaleType = ImageView.ScaleType.CENTER;
        } else {
            if (hashCode == 951526612 && objectFit.equals(LynxVideoManagerLite.CONTAIN)) {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            scaleType = ImageView.ScaleType.CENTER;
        }
        T t = this.mView;
        kotlin.jvm.internal.l.b(t, "mView");
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setScaleType(scaleType);
    }

    @LynxProp(defaultBoolean = true, name = "keeplastframe")
    public final void setKeepLastFrame(boolean enable) {
        this.b = enable;
    }

    @LynxProp(defaultBoolean = false, name = "ignore-attach-status")
    public final void setIgnoreAttachStatus(boolean ignore) {
        Object obj = this.mView;
        if (!ZeusTransformUtils.instanceOf(obj, LynxBytedLottieAnimationView.class)) {
            obj = null;
        }
        LynxBytedLottieAnimationView lynxBytedLottieAnimationView = (LynxBytedLottieAnimationView) ZeusTransformUtils.preCheckCast(obj, LynxBytedLottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxBytedLottieAnimationView != null) {
            lynxBytedLottieAnimationView.setIgnoreAttachStatus(ignore);
        }
    }

    @LynxProp(name = "json")
    public final void setJson(String json) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(json, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        this.k = json;
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setImageAssetDelegate((ImageAssetDelegate) ZeusTransformUtils.preCheckCast(this, ImageAssetDelegate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.E = (CompositionReadyListener) ZeusTransformUtils.preCheckCast(new c(json), CompositionReadyListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LottieCompositionFactory.fromJsonStringAsync(json, (String) null, (ImageAssetDelegateAsync) ZeusTransformUtils.preCheckCast(this, ImageAssetDelegateAsync.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.E);
    }

    @LynxProp(defaultBoolean = false, name = "loop")
    public final void setLoop(boolean loop) {
        if (loop) {
            T t = this.mView;
            kotlin.jvm.internal.l.b(t, "mView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setRepeatCount(-1);
        } else {
            T t2 = this.mView;
            kotlin.jvm.internal.l.b(t2, "mView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t2, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setRepeatCount(0);
        }
    }

    @LynxProp(defaultInt = -1, name = "repetcount")
    public final void setRepeat(int loop) {
        if (loop < 0) {
            loop = -1;
        }
        T t = this.mView;
        kotlin.jvm.internal.l.b(t, "mView");
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setRepeatCount(loop);
    }

    @LynxProp(defaultInt = 1, name = "loop-count")
    public final void setLoopCount(int loopCount) {
        if (loopCount <= 0) {
            T t = this.mView;
            kotlin.jvm.internal.l.b(t, "mView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setRepeatCount(-1);
        } else {
            T t2 = this.mView;
            kotlin.jvm.internal.l.b(t2, "mView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t2, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setRepeatCount(loopCount - 1);
        }
    }

    @LynxProp(name = "src")
    public final void setSrc(String src) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(src, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            return;
        }
        a();
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setImageDrawable((Drawable) null);
        synchronized (this) {
            d();
            ab abVar = ab.a;
        }
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMinFrame(this.A);
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMaxFrame(this.B);
        a(src);
    }

    @LynxProp(name = "src-format")
    public final void setSrcFormat(String src) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(src, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            return;
        }
        a();
        a(src);
    }

    private final void a() {
        if (this.j != null) {
            this.j = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.o = true;
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setImageDrawable((Drawable) null);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lottieAnimationView != null) {
                lottieAnimationView.setImageAssetDelegate((ImageAssetDelegate) null);
                lottieAnimationView.cancelAnimation();
            }
        }
    }

    private final void a(String str) {
        ab abVar = null;
        String a2 = kotlin.e.n.b(str, "./", false, 2, (Object) null) ? com.lynx.tasm.behavior.ui.image.a.a((Context) ZeusTransformUtils.preCheckCast((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str) : str;
        if (kotlin.jvm.internal.l.a(this.k, a2)) {
            return;
        }
        LLog.c("byted-lottie", "start load lottie: " + a2);
        this.k = a2;
        this.v.a(a2);
        this.E = (CompositionReadyListener) ZeusTransformUtils.preCheckCast(new c(this.k), CompositionReadyListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Object obj = this.mView;
        if (!ZeusTransformUtils.instanceOf(obj, LynxBytedLottieAnimationView.class)) {
            obj = null;
        }
        LynxBytedLottieAnimationView lynxBytedLottieAnimationView = (LynxBytedLottieAnimationView) ZeusTransformUtils.preCheckCast(obj, LynxBytedLottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxBytedLottieAnimationView != null) {
            lynxBytedLottieAnimationView.setSrcUrl(this.k);
        }
        IXResourceLoader<XResourceLoadInfo> iXResourceLoader = this.s;
        if (iXResourceLoader != null) {
            String str2 = this.k;
            if (str2 != null) {
                this.l = (XResourceFrom) ZeusTransformUtils.preCheckCast((Object) null, XResourceFrom.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                boolean a3 = kotlin.jvm.internal.l.a(getProps().get("only-local"), true);
                this.C = a3;
                String uri = a3 ? Uri.parse(str2).buildUpon().appendQueryParameter("onlyLocal", "1").build().toString() : str2;
                kotlin.jvm.internal.l.b(uri, "if (mIsOnlyLocal) Uri.pa…).toString() else safeSrc");
                iXResourceLoader.a(uri, (Function1) ZeusTransformUtils.preCheckCast(new k(str2, iXResourceLoader, this, str), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function2) ZeusTransformUtils.preCheckCast(new l(iXResourceLoader, this, str), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                abVar = ab.a;
            }
            if (abVar != null) {
                return;
            }
        }
        b(str);
        ab abVar2 = ab.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0055. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.b(java.lang.String):void");
    }

    @LynxProp(name = "src-polyfill")
    public final void setSrcPolyfill(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap2, "readableMap");
        this.r = readableMap2;
        b();
    }

    @LynxProp(defaultBoolean = false, name = "only-local")
    public final void setOnlyLocal(boolean isOnlyLocal) {
        this.C = isOnlyLocal;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/airbnb/lottie/LottieResult;", "", "kotlin.jvm.PlatformType", "call"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j<V> implements Callable<LottieResult<String>> {
        final /* synthetic */ LynxBytedLottieView a;
        final /* synthetic */ ReadableMap b;
        final /* synthetic */ LottieCallback c;
        final /* synthetic */ LottieComposition d;

        j(LynxBytedLottieView lynxBytedLottieView, ReadableMap readableMap, LottieCallback lottieCallback, LottieComposition lottieComposition) {
            ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LottieCallback lottieCallback2 = (LottieCallback) ZeusTransformUtils.wrapperContextForParams(lottieCallback, LottieCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxBytedLottieView;
            this.b = readableMap2;
            this.c = lottieCallback2;
            this.d = lottieComposition;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public final LottieResult<String> call() {
            ReadableMapKeySetIterator readableMapKeySetIterator;
            j<V> jVar = this;
            ReadableMapKeySetIterator keySetIterator = jVar.b.keySetIterator();
            HashMap hashMap = new HashMap();
            if (jVar.b.size() == 0) {
                jVar.c.onSuccess("");
                return new LottieResult<>("");
            }
            AtomicInteger atomicInteger = new AtomicInteger(jVar.b.size());
            while (keySetIterator.hasNextKey()) {
                String nextKey = keySetIterator.nextKey();
                String string = jVar.b.getString(nextKey);
                LottieImageAsset lottieImageAsset = (LottieImageAsset) ZeusTransformUtils.preCheckCast(jVar.d.getImages().get(nextKey), LottieImageAsset.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (lottieImageAsset != null) {
                    w.d dVar = new w.d();
                    dVar.a = lottieImageAsset.getDirName() + string;
                    LynxBytedLottieView lynxBytedLottieView = jVar.a;
                    String d = lynxBytedLottieView.d((String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    kotlin.jvm.internal.l.b(nextKey, Api.KEY_ENCRYPT_RESP_KEY);
                    readableMapKeySetIterator = keySetIterator;
                    lynxBytedLottieView.a(d, nextKey, lottieImageAsset, (a) ZeusTransformUtils.preCheckCast(new a(dVar, this, string, nextKey, hashMap, atomicInteger), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } else {
                    readableMapKeySetIterator = keySetIterator;
                }
                jVar = this;
                keySetIterator = readableMapKeySetIterator;
            }
            return new LottieResult<>("");
        }

        /* compiled from: LynxBytedLottieView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$fetchPolyfillBitmap$1$1$1", "Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$BitmapLoadCallback;", "onFailed", "", "msg", "", "onSuccess", "bitmap", "Landroid/graphics/Bitmap;", "id", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class a implements a {
            final /* synthetic */ w.d a;
            final /* synthetic */ j b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ HashMap e;
            final /* synthetic */ AtomicInteger f;

            a(w.d dVar, j jVar, String str, String str2, HashMap hashMap, AtomicInteger atomicInteger) {
                this.a = dVar;
                this.b = jVar;
                this.c = str;
                this.d = str2;
                this.e = hashMap;
                this.f = atomicInteger;
            }

            @Override // com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.a
            public void a(final Bitmap bitmap, final String str) {
                kotlin.jvm.internal.l.d(bitmap, "bitmap");
                kotlin.jvm.internal.l.d(str, "id");
                com.lynx.tasm.utils.k.a((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.j.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((Map) ZeusTransformUtils.preCheckCast(a.this.e, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(str, bitmap);
                        if (a.this.f.decrementAndGet() == 0) {
                            Iterator it = ((Map) ZeusTransformUtils.preCheckCast(a.this.e, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                Bitmap bitmap2 = (Bitmap) ZeusTransformUtils.preCheckCast(entry.getValue(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                LottieImageAsset lottieImageAsset = (LottieImageAsset) ZeusTransformUtils.preCheckCast(a.this.b.d.getImages().get(str2), LottieImageAsset.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                if (lottieImageAsset != null) {
                                    lottieImageAsset.setBitmap(bitmap2);
                                }
                            }
                            a.this.b.c.onSuccess("");
                        }
                    }
                }, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.a
            public void a(String str) {
                kotlin.jvm.internal.l.d(str, "msg");
                if (!kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    LynxBytedLottieView.a(this.b.a, "fetch polyfill bitmap failed, map: " + this.b.b + ", path: " + ((String) ZeusTransformUtils.preCheckCast(this.a.a, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + ", msg: " + str, (String) ZeusTransformUtils.preCheckCast(this.a.a, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0, 4, null);
                }
                this.b.c.onFailed();
            }
        }
    }

    private final void a(LottieComposition lottieComposition, ReadableMap readableMap, LottieCallback<String> lottieCallback) {
        new com.bytedance.ies.xelement.bytedlottie.xutil.b((Callable) ZeusTransformUtils.preCheckCast(new j(this, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (LottieCallback) ZeusTransformUtils.wrapperContextForParams(lottieCallback, LottieCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lottieComposition), Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        ReadableMap readableMap;
        Log.d("byted-lottie", "start polyfill composition");
        LottieComposition lottieComposition = this.w;
        if (lottieComposition == null || (readableMap = this.r) == null) {
            return;
        }
        a(lottieComposition, readableMap, (LottieCallback<String>) ZeusTransformUtils.preCheckCast(new m(lottieComposition, this), LottieCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007¸\u0006\b"}, d2 = {"com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$polyfillComposition$1$1$1", "Lcom/airbnb/lottie/LottieCallback;", "", "onFailed", "", "onSuccess", "t", "x-element-bdlottie_newelement", "com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$$special$$inlined$let$lambda$3"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class m implements LottieCallback<String> {
        final /* synthetic */ LottieComposition a;
        final /* synthetic */ LynxBytedLottieView b;

        m(LottieComposition lottieComposition, LynxBytedLottieView lynxBytedLottieView) {
            this.a = lottieComposition;
            this.b = lynxBytedLottieView;
        }

        public /* synthetic */ void onSuccess(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(String str) {
            LottieComposition composition;
            kotlin.jvm.internal.l.d(str, "t");
            LynxBytedLottieView lynxBytedLottieView = this.b;
            LottieAnimationView b = LynxBytedLottieView.b(lynxBytedLottieView);
            int frame = b != null ? b.getFrame() : 0;
            LottieAnimationView b2 = LynxBytedLottieView.b(this.b);
            LynxBytedLottieView.a(lynxBytedLottieView, "ready", lynxBytedLottieView.a(frame, (int) ((b2 == null || (composition = b2.getComposition()) == null) ? 0.0f : composition.getDurationFrames()), this.b.h, this.b.q));
            this.b.v.b(this.b.k);
            if (this.b.c && this.b.o) {
                LynxBytedLottieView.b(this.b).playAnimation();
            }
        }

        public void onFailed() {
            String str = "fetch polyfill bitmap " + this.b.r + " failed";
            LynxBytedLottieView lynxBytedLottieView = this.b;
            LynxBytedLottieView.a(lynxBytedLottieView, PlayerMonitorEvent.LEVEL_ERROR, lynxBytedLottieView.a(1, str));
            LLog.e("byted-lottie", "fetch polyfill Bitmap mSrcUrl=" + this.b.j + ", filePath=" + this.b.r + " not exists.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        int b2 = kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), '/', 0, false, 6, (Object) null);
        if (b2 <= 0) {
            LLog.e("byted-lottie", "uri is error:" + str);
            return;
        }
        if (str != null) {
            String substring = str.substring(0, b2);
            kotlin.jvm.internal.l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            this.j = substring;
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setImageAssetDelegate((ImageAssetDelegate) ZeusTransformUtils.preCheckCast(this, ImageAssetDelegate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        throw new u("null cannot be cast to non-null type java.lang.String");
    }

    @LynxProp(defaultInt = 0, name = "startframe")
    public final void setStartFrame(int startFrame) {
        this.A = startFrame;
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMinFrame(startFrame);
    }

    @LynxProp(defaultInt = -1, name = "endframe")
    public final void setEndFrame(int endFrame) {
        if (endFrame < 0) {
            this.B = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMaxFrame(CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
        } else {
            this.B = endFrame;
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMaxFrame(endFrame);
        }
    }

    @LynxProp(defaultInt = 0, name = "start-frame")
    public final void setStartFrame2(int startFrame) {
        setStartFrame(startFrame);
    }

    @LynxProp(defaultInt = -1, name = "end-frame")
    public final void setEndFrame2(int endFrame) {
        setEndFrame(endFrame);
    }

    @LynxProp(name = "auto-reverse")
    public final void setReverseMode(boolean isAutoReverse) {
        if (isAutoReverse) {
            T t = this.mView;
            kotlin.jvm.internal.l.b(t, "mView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setRepeatMode(2);
        } else {
            T t2 = this.mView;
            kotlin.jvm.internal.l.b(t2, "mView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t2, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setRepeatMode(1);
        }
    }

    @LynxUIMethod
    public final void play(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap, Api.COL_PARAM);
        kotlin.jvm.internal.l.d(callback2, "callback");
        String uuid = UUID.randomUUID().toString();
        kotlin.jvm.internal.l.b(uuid, "UUID.randomUUID().toString()");
        this.q = uuid;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            try {
                ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).playAnimation();
                callback2.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e2) {
                javaOnlyMap.putString("message:", e2.getMessage());
                callback2.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback2.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void pause(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap, Api.COL_PARAM);
        kotlin.jvm.internal.l.d(callback2, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            try {
                ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).pauseAnimation();
                callback2.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e2) {
                javaOnlyMap.putString("message:", e2.getMessage());
                callback2.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback2.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void resume(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap, Api.COL_PARAM);
        kotlin.jvm.internal.l.d(callback2, "callback");
        String uuid = UUID.randomUUID().toString();
        kotlin.jvm.internal.l.b(uuid, "UUID.randomUUID().toString()");
        this.q = uuid;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            try {
                ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).resumeAnimation();
                callback2.invoke(0, javaOnlyMap);
            } catch (Exception e2) {
                javaOnlyMap.putString("message:", e2.getMessage());
                callback2.invoke(1, javaOnlyMap);
            }
        } else {
            javaOnlyMap.putString("message", "view is not exist");
            callback2.invoke(1, javaOnlyMap);
        }
        if (this.mView == 0) {
            javaOnlyMap.putString("message", "view is not exist");
            callback2.invoke(1, javaOnlyMap);
        }
    }

    @LynxUIMethod
    public final void stop(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap, Api.COL_PARAM);
        kotlin.jvm.internal.l.d(callback2, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            try {
                c();
                callback2.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e2) {
                javaOnlyMap.putString("message:", e2.getMessage());
                callback2.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback2.invoke(1, javaOnlyMap);
    }

    private final void c() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            Drawable drawable = lottieAnimationView.getDrawable();
            if (!ZeusTransformUtils.instanceOf(drawable, LottieDrawable.class)) {
                drawable = null;
            }
            LottieDrawable lottieDrawable = (LottieDrawable) ZeusTransformUtils.preCheckCast(drawable, LottieDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lottieDrawable != null) {
                lottieDrawable.stop();
            }
        }
    }

    @LynxUIMethod
    public final void getDuration(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap, Api.COL_PARAM);
        kotlin.jvm.internal.l.d(callback2, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            T t = this.mView;
            if (t == 0) {
                kotlin.jvm.internal.l.a();
            }
            javaOnlyMap.putInt("data", (int) ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDuration());
            callback2.invoke(0, javaOnlyMap);
            return;
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback2.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void isAnimating(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap, Api.COL_PARAM);
        kotlin.jvm.internal.l.d(callback2, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            T t = this.mView;
            kotlin.jvm.internal.l.b(t, "mView");
            javaOnlyMap.putBoolean("data", ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isAnimating());
            callback2.invoke(0, javaOnlyMap);
            return;
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback2.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void listenAnimationUpdate(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap, Api.COL_PARAM);
        kotlin.jvm.internal.l.d(callback2, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            javaOnlyMap.putBoolean("data", true);
            this.n = readableMap.getBoolean("isListen");
            callback2.invoke(0, javaOnlyMap);
        } else {
            javaOnlyMap.putString("message", "view is not exist");
            callback2.invoke(1, javaOnlyMap);
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap, Api.COL_PARAM);
        kotlin.jvm.internal.l.d(callback2, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0) {
            int i2 = readableMap.getInt("frame");
            T t = this.mView;
            kotlin.jvm.internal.l.b(t, "mView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(t, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setFrame(i2);
            callback2.invoke(0, javaOnlyMap);
            return;
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback2.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void subscribeUpdateEvent(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap, Api.COL_PARAM);
        int i2 = readableMap.getInt("frame");
        Log.d("byted-lottie", "subscribeUpdateEvent: " + i2);
        if (this.t.contains(Integer.valueOf(i2))) {
            if (callback2 != null) {
                callback2.invoke(1, "already subscribeUpdateEvent with " + i2 + " frame");
                return;
            }
            return;
        }
        this.t.add(Integer.valueOf(i2));
        List<Integer> list = this.t;
        if (list.size() > 1) {
            s.a(list, (Comparator) ZeusTransformUtils.preCheckCast(new r(), Comparator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (callback2 != null) {
            callback2.invoke(0);
        }
    }

    @LynxUIMethod
    public final void unsubscribeUpdateEvent(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap, Api.COL_PARAM);
        int i2 = readableMap.getInt("frame");
        if (this.t.contains(Integer.valueOf(i2))) {
            this.t.remove(Integer.valueOf(i2));
            if (callback2 != null) {
                callback2.invoke(0);
                return;
            }
            return;
        }
        if (callback2 != null) {
            callback2.invoke(1, i2 + " frame is not subscribed");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (this.c && !this.d && !this.i && this.o) {
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).playAnimation();
        }
        this.i = false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, com.lynx.tasm.b.a> events) {
        Map<String, com.lynx.tasm.b.a> map = (Map) ZeusTransformUtils.wrapperContextForParams(events, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map);
        this.e = map != null ? map.keySet() : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> a(int i2, int i3, int i4, String str) {
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        map.put("current", Integer.valueOf(i2));
        map.put("total", Integer.valueOf(i3));
        map.put("loopIndex", Integer.valueOf(i4));
        map.put("animationID", str);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> a(int i2, String str) {
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        map.put("code", Integer.valueOf(i2));
        map.put("msg", str);
        return map;
    }

    private final void a(String str, Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set<String> set = this.e;
        if (set == null || !set.contains(str)) {
            return;
        }
        if (com.lynx.tasm.utils.k.a()) {
            b(str, map2);
        } else {
            com.lynx.tasm.utils.k.a((Runnable) ZeusTransformUtils.preCheckCast(new q(this, str, map2), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class q implements Runnable {
        final /* synthetic */ LynxBytedLottieView a;
        final /* synthetic */ String b;
        final /* synthetic */ Map c;

        q(LynxBytedLottieView lynxBytedLottieView, String str, Map map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxBytedLottieView;
            this.b = str;
            this.c = map2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LynxBytedLottieView.b(this.a, this.b, this.c);
        }
    }

    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$sendEvent$1", "Lcom/lynx/tasm/event/LynxCustomEvent;", "eventParams", "", "", "", "paramsName", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class p extends com.lynx.tasm.b.b {
        final /* synthetic */ LynxBytedLottieView a;
        final /* synthetic */ Map b;
        final /* synthetic */ String c;

        @Override // com.lynx.tasm.b.b
        public String b() {
            return "detail";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(LynxBytedLottieView lynxBytedLottieView, Map map, String str, int i, String str2) {
            super(i, str2);
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxBytedLottieView;
            this.b = map2;
            this.c = str;
        }

        @Override // com.lynx.tasm.b.b
        public Map<String, Object> a() {
            return this.b;
        }
    }

    private final void b(String str, Map<String, Object> map) {
        com.lynx.tasm.c j2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null || (j2 = jVar.j()) == null) {
            return;
        }
        j2.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(new p(this, map2, str, getSign(), str), com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public Bitmap fetchBitmap(LottieImageAsset asset) {
        LLog.e("byted-lottie", "fetch bitmap should not be called!!!");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0173, code lost:
    
        if (r9 != null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void fetchBitmapAsync(com.airbnb.lottie.LottieImageAsset r13, com.airbnb.lottie.LottieCallback<android.graphics.Bitmap> r14) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.fetchBitmapAsync(com.airbnb.lottie.LottieImageAsset, com.airbnb.lottie.LottieCallback):void");
    }

    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$fetchBitmapAsync$1", "Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$BitmapLoadCallback;", "onFailed", "", "msg", "", "onSuccess", "bitmap", "Landroid/graphics/Bitmap;", "id", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i implements a {
        final /* synthetic */ LynxBytedLottieView a;
        final /* synthetic */ LottieCallback b;
        final /* synthetic */ String c;

        i(LynxBytedLottieView lynxBytedLottieView, LottieCallback lottieCallback, String str) {
            LottieCallback lottieCallback2 = (LottieCallback) ZeusTransformUtils.wrapperContextForParams(lottieCallback, LottieCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxBytedLottieView;
            this.b = lottieCallback2;
            this.c = str;
        }

        @Override // com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.a
        public void a(Bitmap bitmap, String str) {
            kotlin.jvm.internal.l.d(bitmap, "bitmap");
            kotlin.jvm.internal.l.d(str, "id");
            this.b.onSuccess(bitmap);
        }

        @Override // com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "msg");
            this.a.o = false;
            if (!kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                LynxBytedLottieView.a(this.a, "useXResourceFrom: " + this.a.l + ", mSrcUrl: " + this.a.j + ", path: " + this.c + ", msg: " + str, this.c, 0, 4, null);
            }
            String str2 = "fetch bitmap failed, useXResourceFrom: " + this.a.l + ", path: " + this.c;
            LynxBytedLottieView lynxBytedLottieView = this.a;
            LynxBytedLottieView.a(lynxBytedLottieView, PlayerMonitorEvent.LEVEL_ERROR, lynxBytedLottieView.a(1, str2));
            LLog.e("byted-lottie", "fetchBitmap mSrcUrl=`" + this.a.j + "`, filePath=`" + this.c + "` not exists.");
            this.b.onFailed();
        }
    }

    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$fetchBitmapAsync$2$1", "Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$BitmapLoadCallback;", "onFailed", "", "msg", "", "onSuccess", "bitmap", "Landroid/graphics/Bitmap;", "id", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h implements a {
        final /* synthetic */ w.d a;
        final /* synthetic */ LynxBytedLottieView b;
        final /* synthetic */ LottieImageAsset c;
        final /* synthetic */ LottieCallback d;

        h(w.d dVar, LynxBytedLottieView lynxBytedLottieView, LottieImageAsset lottieImageAsset, LottieCallback lottieCallback) {
            LottieCallback lottieCallback2 = (LottieCallback) ZeusTransformUtils.wrapperContextForParams(lottieCallback, LottieCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = dVar;
            this.b = lynxBytedLottieView;
            this.c = lottieImageAsset;
            this.d = lottieCallback2;
        }

        @Override // com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.a
        public void a(Bitmap bitmap, String str) {
            kotlin.jvm.internal.l.d(bitmap, "bitmap");
            kotlin.jvm.internal.l.d(str, "id");
            this.d.onSuccess(bitmap);
        }

        @Override // com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "msg");
            this.b.o = false;
            if (!kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                LynxBytedLottieView.a(this.b, "use mSrcDir, mSrcUrl: " + this.b.j + ", path: " + ((String) ZeusTransformUtils.preCheckCast(this.a.a, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + ", msg: " + str, (String) ZeusTransformUtils.preCheckCast(this.a.a, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0, 4, null);
            }
            String str2 = "request resource from " + ((String) ZeusTransformUtils.preCheckCast(this.a.a, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + " failed";
            LynxBytedLottieView lynxBytedLottieView = this.b;
            LynxBytedLottieView.a(lynxBytedLottieView, PlayerMonitorEvent.LEVEL_ERROR, lynxBytedLottieView.a(1, str2));
            this.b.v.a(this.b.k, (String) ZeusTransformUtils.preCheckCast(this.a.a, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str2);
            LLog.e("byted-lottie", "fetchBitmap failed, mSrcUrl=`" + this.b.j + "`, url=`" + ((String) ZeusTransformUtils.preCheckCast(this.a.a, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + '`');
            this.d.onFailed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.facebook.common.g.a<Bitmap> a(com.facebook.common.g.a<Bitmap> aVar, int i2, int i3, String str) {
        com.facebook.common.g.a<Bitmap> a2;
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(aVar.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            kotlin.jvm.internal.l.b(bitmap, "bm");
            if (bitmap.getWidth() == i2 && bitmap.getHeight() == i3) {
                a2 = aVar.c();
            } else {
                a2 = com.facebook.common.g.a.a(Bitmap.createScaledBitmap(bitmap, i2, i3, false), (com.facebook.common.g.c) ZeusTransformUtils.preCheckCast(com.facebook.imagepipeline.b.g.a(), com.facebook.common.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return a2;
        } catch (Exception e2) {
            e2.printStackTrace();
            a("scale image failed, and detail is " + e2, str, 2);
            return null;
        }
    }

    public final void a(String str, LottieImageAsset lottieImageAsset, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(lottieImageAsset, "asset");
        kotlin.jvm.internal.l.d(aVar2, "callback");
        a(str, str, lottieImageAsset, aVar2);
    }

    public final void a(String str, String str2, LottieImageAsset lottieImageAsset, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(str2, "id");
        kotlin.jvm.internal.l.d(lottieImageAsset, "asset");
        kotlin.jvm.internal.l.d(aVar2, "callback");
        String a2 = com.lynx.tasm.behavior.ui.image.a.a((Context) ZeusTransformUtils.preCheckCast((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        LLog.c("byted-lottie", "requestBitmap: " + a2);
        Uri parse = Uri.parse(a2);
        if (parse == null || parse.getPath() == null) {
            this.o = false;
            aVar2.a("uri.path is null and uri is " + parse);
            return;
        }
        com.facebook.imagepipeline.k.c a3 = com.facebook.imagepipeline.k.c.a(parse).a(Priority.HIGH);
        com.lynx.tasm.ui.image.b.b.a(a3);
        String path = parse.getPath();
        if (path != null && !lottieImageAsset.isHasAlpha()) {
            kotlin.jvm.internal.l.b(a3, "builder");
            a3.a((com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new n(path, this, lottieImageAsset, a3), com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a4 = com.facebook.drawee.backends.pipeline.c.c().a(a3.s(), "byted-lottie");
        if (a4 == null) {
            aVar2.a(str);
        } else {
            a4.a((com.facebook.b.e) ZeusTransformUtils.preCheckCast(new o(this, a2, aVar2, lottieImageAsset, str2, a4), com.facebook.b.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Executor) ZeusTransformUtils.preCheckCast(com.facebook.common.b.a.a(), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$requestBitmapSync$1$1", "Lcom/facebook/imagepipeline/request/BasePostprocessor;", "process", "Lcom/facebook/common/references/CloseableReference;", "Landroid/graphics/Bitmap;", "sourceBitmap", "bitmapFactory", "Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class n extends com.facebook.imagepipeline.k.a {
        final /* synthetic */ String a;
        final /* synthetic */ LynxBytedLottieView b;
        final /* synthetic */ LottieImageAsset c;
        final /* synthetic */ com.facebook.imagepipeline.k.c d;

        n(String str, LynxBytedLottieView lynxBytedLottieView, LottieImageAsset lottieImageAsset, com.facebook.imagepipeline.k.c cVar) {
            this.a = str;
            this.b = lynxBytedLottieView;
            this.c = lottieImageAsset;
            this.d = cVar;
        }

        @Override // com.facebook.imagepipeline.k.a, com.facebook.imagepipeline.k.d
        public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, com.facebook.imagepipeline.b.f fVar) {
            kotlin.jvm.internal.l.d(bitmap, "sourceBitmap");
            kotlin.jvm.internal.l.d(fVar, "bitmapFactory");
            LLog.c("byted-lottie", "some memory is wasted, recreate the bitmap with 565");
            com.facebook.common.g.a<Bitmap> aVar = (com.facebook.common.g.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                try {
                    aVar = fVar.a(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.RGB_565);
                    new Canvas((Bitmap) ZeusTransformUtils.preCheckCast(aVar.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    return com.facebook.common.g.a.b(aVar);
                } catch (Exception e) {
                    e.printStackTrace();
                    this.b.a("error happened when change bitmap from ARG_8888 to RGB_565, imagePath is " + this.a, this.a, 3);
                    com.facebook.common.g.a.c(aVar);
                    return super.a(bitmap, fVar);
                }
            } finally {
                com.facebook.common.g.a.c(aVar);
            }
        }
    }

    /* compiled from: LynxBytedLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0005H\u0014J\u0018\u0010\b\u001a\u00020\u00032\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006H\u0014¨\u0006\u000b"}, d2 = {"com/bytedance/ies/xelement/bytedlottie/LynxBytedLottieView$requestBitmapSync$cb$1", "Lcom/facebook/imagepipeline/datasource/BaseBitmapReferenceDataSubscriber;", "onFailureImpl", "", "dataSource", "Lcom/facebook/datasource/DataSource;", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "onNewResultImpl", "bitmapReference", "Landroid/graphics/Bitmap;", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class o extends com.facebook.imagepipeline.d.c {
        final /* synthetic */ LynxBytedLottieView a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;
        final /* synthetic */ LottieImageAsset d;
        final /* synthetic */ String e;
        final /* synthetic */ com.facebook.b.c f;

        o(LynxBytedLottieView lynxBytedLottieView, String str, a aVar, LottieImageAsset lottieImageAsset, String str2, com.facebook.b.c cVar) {
            a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxBytedLottieView;
            this.b = str;
            this.c = aVar2;
            this.d = lottieImageAsset;
            this.e = str2;
            this.f = cVar2;
        }

        @Override // com.facebook.b.b
        public void onFailureImpl(com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar) {
            com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar2 == null) {
                kotlin.jvm.internal.l.a();
            }
            Throwable f = cVar2.f();
            StringBuilder sb = new StringBuilder();
            sb.append("requestBitmap failed! url: ");
            sb.append(this.b);
            sb.append(" Reason: ");
            sb.append(f != null ? f.getMessage() : null);
            LLog.c("byted-lottie", sb.toString());
            a aVar = this.c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" error msg is ");
            sb2.append(f != null ? f.getMessage() : null);
            sb2.append('}');
            aVar.a(sb2.toString());
            cVar2.h();
        }

        @Override // com.facebook.imagepipeline.d.c
        public void a(com.facebook.common.g.a<Bitmap> aVar) {
            LLog.c("byted-lottie", "requestBitmap success. url: " + this.b);
            if (aVar != null) {
                synchronized (this.a) {
                    if (this.a.D) {
                        this.c.a("the lottie-view is destroyed already.");
                        return;
                    }
                    LynxBytedLottieView lynxBytedLottieView = this.a;
                    int width = this.d.getWidth();
                    int height = this.d.getHeight();
                    String str = this.b;
                    kotlin.jvm.internal.l.b(str, "redirectUrl");
                    com.facebook.common.g.a a = lynxBytedLottieView.a(aVar, width, height, str);
                    if (a != null) {
                        this.a.z.add(a);
                        try {
                            Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(a.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (bitmap != null) {
                                this.c.a(bitmap, this.e);
                            } else {
                                LLog.e("byted-lottie", "requestBitmapSync, onNewResultImpl");
                                this.c.a(this.e);
                            }
                        } catch (Exception e) {
                            LLog.e("byted-lottie", "requestBitmapSync, onNewResultImpl, error is " + e);
                            this.c.a(this.e);
                        }
                    } else {
                        this.c.a("failed when scaleBitmap");
                    }
                    ab abVar = ab.a;
                }
            }
            this.f.h();
        }
    }

    private final void d() {
        Iterator<com.facebook.common.g.a<?>> it = this.z.iterator();
        while (it.hasNext()) {
            com.facebook.common.g.a.c((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(it.next(), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        this.z.clear();
    }

    static /* synthetic */ void a(LynxBytedLottieView lynxBytedLottieView, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        lynxBytedLottieView.a(str, str2, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, int i2) {
        a(PlayerMonitorEvent.LEVEL_ERROR, a(i2, str));
        this.v.a(this.k, str2, str);
        LLog.e("byted-lottie", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d(String str) {
        String a2;
        XResourceFrom xResourceFrom = this.l;
        if (xResourceFrom != null) {
            int i2 = com.bytedance.ies.xelement.bytedlottie.d.b[xResourceFrom.ordinal()];
            if (i2 == 1) {
                if (kotlin.e.n.b(str, "http://", false, 2, (Object) null) || kotlin.e.n.b(str, com.bytedance.geckox.net.Api.SCHEMA_HTTPS, false, 2, (Object) null)) {
                    return str;
                }
                return this.j + '/' + str;
            }
            if (i2 == 2) {
                if (kotlin.e.n.b(str, "http://", false, 2, (Object) null) || kotlin.e.n.b(str, com.bytedance.geckox.net.Api.SCHEMA_HTTPS, false, 2, (Object) null)) {
                    a2 = com.lynx.tasm.behavior.ui.image.a.a((Context) ZeusTransformUtils.preCheckCast((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
                } else {
                    a2 = this.j + '/' + str;
                }
                kotlin.jvm.internal.l.b(a2, "result");
                if (!kotlin.e.n.b(a2, "file:", false, 2, (Object) null)) {
                    a2 = "file:" + a2;
                }
                kotlin.jvm.internal.l.b(a2, "result");
                return a2;
            }
            if (i2 != 3 || kotlin.e.n.b(str, "http://", false, 2, (Object) null) || kotlin.e.n.b(str, com.bytedance.geckox.net.Api.SCHEMA_HTTPS, false, 2, (Object) null)) {
                return str;
            }
            return this.j + '/' + str;
        }
        return str;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeAllAnimatorListeners();
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeAllUpdateListeners();
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeAllLottieOnCompositionLoadedListener();
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).cancelAnimation();
        synchronized (this) {
            d();
            Object obj = this.mView;
            if (!ZeusTransformUtils.instanceOf(obj, LynxBytedLottieAnimationView.class)) {
                obj = null;
            }
            LynxBytedLottieAnimationView lynxBytedLottieAnimationView = (LynxBytedLottieAnimationView) ZeusTransformUtils.preCheckCast(obj, LynxBytedLottieAnimationView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBytedLottieAnimationView != null) {
                lynxBytedLottieAnimationView.setDestroyed(true);
            }
            this.D = true;
            ab abVar = ab.a;
        }
    }
}

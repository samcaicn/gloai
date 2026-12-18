package com.bytedance.android.livesdk.preview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.api.callback_.EmptyCallbackWrapper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.android.live.base.model.preview.DouyinLabelModel;
import com.bytedance.android.live.base.model.preview.PreviewAnchorModel;
import com.bytedance.android.live.base.model.preview.PreviewEndModel;
import com.bytedance.android.live.base.model.preview.PreviewTagModel;
import com.bytedance.android.live.base.model.preview.RoomGuideModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.data.a_.a_.a;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.live.api.DislikeApi;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.preview.audio.AudioLivePreviewManager;
import com.bytedance.android.livesdk.preview.c;
import com.bytedance.android.livesdk.preview.video.VideoTalkPreviewManager;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdk.utils.bx;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.SpliceLabel;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.android.livesdkapi.roomplayer.EnterFromMerge;
import com.bytedance.android.livesdkapi.roomplayer.EnterMethod;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewCoverView;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LivePreviewCoverView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \u0086\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u0086\u0002B9\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J,\u0010\u0099\u0001\u001a\u0002042\u0006\u0010G\u001a\u00020\u000f2\u0007\u0010\u009a\u0001\u001a\u00020\u000f2\u0007\u0010\u009b\u0001\u001a\u00020\u000f2\u0007\u0010\u009c\u0001\u001a\u00020\u000fH\u0002J\u001b\u0010\u009d\u0001\u001a\u0002042\u0007\u0010\u009e\u0001\u001a\u00020\u000f2\u0007\u0010\u009c\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010\u009f\u0001\u001a\u0002042\u0007\u0010 \u0001\u001a\u000201H\u0002J\u0012\u0010¡\u0001\u001a\u0002042\u0007\u0010¢\u0001\u001a\u00020\u000fH\u0002J\t\u0010£\u0001\u001a\u000204H\u0002J\t\u0010¤\u0001\u001a\u000204H\u0002J\u0012\u0010¥\u0001\u001a\u0002042\u0007\u0010¦\u0001\u001a\u00020:H\u0002J\t\u0010§\u0001\u001a\u000204H\u0002J\u0012\u0010¨\u0001\u001a\u0002042\u0007\u0010©\u0001\u001a\u000201H\u0016J\u0012\u0010ª\u0001\u001a\u0002042\u0007\u0010«\u0001\u001a\u00020\u000fH\u0016J\t\u0010¬\u0001\u001a\u000204H\u0002J\t\u0010\u00ad\u0001\u001a\u000204H\u0002J\u0012\u0010®\u0001\u001a\u0002042\u0007\u0010¯\u0001\u001a\u000201H\u0002J\u0012\u0010°\u0001\u001a\u0002042\u0007\u0010±\u0001\u001a\u00020KH\u0003J7\u0010²\u0001\u001a\u00030³\u00012\u0007\u0010´\u0001\u001a\u00020\u000f2\u0007\u0010µ\u0001\u001a\u00020\u000f2\u0007\u0010¶\u0001\u001a\u00020\u000f2\u0007\u0010·\u0001\u001a\u00020\u000f2\u0007\u0010¸\u0001\u001a\u00020FH\u0002J\u0016\u0010¹\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120º\u0001H\u0002J\t\u0010»\u0001\u001a\u00020KH\u0002J\u0007\u0010¼\u0001\u001a\u00020\u000bJ\t\u0010½\u0001\u001a\u00020KH\u0016J\t\u0010¾\u0001\u001a\u00020RH\u0016J\t\u0010¿\u0001\u001a\u000204H\u0002J\t\u0010À\u0001\u001a\u000204H\u0002J\u0007\u0010Á\u0001\u001a\u000201J\u0012\u0010Â\u0001\u001a\u0002012\u0007\u0010Ã\u0001\u001a\u00020\u000fH\u0016J\u0012\u0010Ä\u0001\u001a\u0002042\u0007\u0010Å\u0001\u001a\u00020\u0012H\u0002J\t\u0010Æ\u0001\u001a\u000204H\u0002J\t\u0010Ç\u0001\u001a\u000204H\u0002J\u0012\u0010È\u0001\u001a\u0002042\u0007\u0010É\u0001\u001a\u000201H\u0002J\u0007\u0010Ê\u0001\u001a\u000204J\t\u0010Ë\u0001\u001a\u000204H\u0002J\t\u0010Ì\u0001\u001a\u000204H\u0002J\u0012\u0010Í\u0001\u001a\u0002042\u0007\u0010Î\u0001\u001a\u00020:H\u0002J\t\u0010Ï\u0001\u001a\u000204H\u0002J\t\u0010Ð\u0001\u001a\u000204H\u0002J\t\u0010Ñ\u0001\u001a\u000204H\u0002J\t\u0010Ò\u0001\u001a\u000204H\u0002J\t\u0010Ó\u0001\u001a\u000204H\u0002J\t\u0010Ô\u0001\u001a\u000204H\u0002J\u001f\u0010Õ\u0001\u001a\u0005\u0018\u00010Ö\u00012\b\u0010×\u0001\u001a\u00030Ø\u00012\u0007\u0010Ù\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010Ú\u0001\u001a\u0002042\u0007\u0010¢\u0001\u001a\u00020\u000fH\u0016J\u001d\u0010Û\u0001\u001a\u0002042\u0006\u0010G\u001a\u00020\u000f2\n\u0010Ü\u0001\u001a\u0005\u0018\u00010³\u0001H\u0016J\t\u0010Ý\u0001\u001a\u000204H\u0016J\u0015\u0010Þ\u0001\u001a\u0002042\n\u0010ß\u0001\u001a\u0005\u0018\u00010à\u0001H\u0016J\t\u0010á\u0001\u001a\u000204H\u0016J-\u0010â\u0001\u001a\u0002042\u0010\u0010ã\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0012\u0018\u00010ä\u00012\n\u0010å\u0001\u001a\u0005\u0018\u00010æ\u0001H\u0016¢\u0006\u0003\u0010ç\u0001J\u001c\u0010è\u0001\u001a\u00020\u000f2\n\b\u0001\u0010é\u0001\u001a\u00030Ø\u00012\u0007\u0010ê\u0001\u001a\u00020\u000fJ\u0013\u0010ë\u0001\u001a\u0002042\b\u0010ì\u0001\u001a\u00030í\u0001H\u0002J\t\u0010î\u0001\u001a\u000204H\u0016J\t\u0010ï\u0001\u001a\u000204H\u0002J\u0012\u0010ð\u0001\u001a\u0002042\u0007\u0010ñ\u0001\u001a\u00020RH\u0016J\u0012\u0010ò\u0001\u001a\u0002042\t\u0010ó\u0001\u001a\u0004\u0018\u000106J\u0010\u0010ô\u0001\u001a\u0002042\u0007\u0010õ\u0001\u001a\u00020\u000bJ\u0010\u0010ö\u0001\u001a\u0002042\u0007\u0010÷\u0001\u001a\u000201J\u0015\u0010ø\u0001\u001a\u0002042\n\u0010ù\u0001\u001a\u0005\u0018\u00010ú\u0001H\u0016J\t\u0010û\u0001\u001a\u000204H\u0002J\t\u0010ü\u0001\u001a\u000204H\u0002J\u0007\u0010ý\u0001\u001a\u000204J\u0012\u0010þ\u0001\u001a\u0002042\u0007\u0010Î\u0001\u001a\u00020:H\u0016J\u0012\u0010þ\u0001\u001a\u0002042\u0007\u0010ÿ\u0001\u001a\u00020\u0012H\u0016J\u0007\u0010\u0080\u0002\u001a\u000204J\t\u0010\u0081\u0002\u001a\u000204H\u0002J$\u0010\u0082\u0002\u001a\u000204*\u00020R2\u0015\u0010\u0083\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u0085\u0002\u0012\u0004\u0012\u0002040\u0084\u0002H\u0002R\u0014\u0010\u0011\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0014\u0010\u001d\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0014\u0010\u001f\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0014\u0010!\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0014\u0010#\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0014\u0010%\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0014R\u0014\u0010'\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0014R\u0014\u0010)\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0014R\u0014\u0010+\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0014R\u0014\u0010-\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0014R\u0010\u0010/\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00102\u001a\n\u0012\u0004\u0012\u000204\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010=\u001a\u000201X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010A\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010>\"\u0004\bB\u0010@R\u000e\u0010C\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010D\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020PX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010RX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\u001a\u00020PX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020`X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020PX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020PX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020`X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020hX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020jX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020jX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020mX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020jX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020`X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020`X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020jX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020hX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020xX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010y\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010z\u001a\u0004\u0018\u00010:X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u000e\u0010\u007f\u001a\u00020hX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020jX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020jX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020jX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u008b\u0001\u001a\u00030\u008c\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\u0090\u0001\u001a\u00020\u000fX\u0084\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0012\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0087\u0002"}, d2 = {"Lcom/bytedance/android/livesdk/preview/LivePreviewCoverView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePreviewCoverView;", "Lcom/bytedance/android/livesdk/preview/IPreviewLinkCallback;", "Lcom/bytedance/android/live/liveinteract/api/data/sei/utils/IBaseLiveSeiHelpForHost$Callback;", "Lcom/bytedance/android/livesdk/preview/AutoEnterLiveManager$AutoEnterItem;", "context", "Landroid/content/Context;", Api.COL_PARAM, "Lcom/bytedance/android/livesdkapi/roomplayer/LiveMetricsParams;", "customArgs", "Landroid/os/Bundle;", "attr", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/roomplayer/LiveMetricsParams;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V", "AUTO_ENTER", "", "getAUTO_ENTER", "()Ljava/lang/String;", "BOTTOM_PADDING", "getBOTTOM_PADDING", "BUNDLE_KEY_PREF", "getBUNDLE_KEY_PREF", "FROM_DOUYIN_BG_COLOR", "getFROM_DOUYIN_BG_COLOR", "FROM_DOUYIN_BG_COLOR_V2", "getFROM_DOUYIN_BG_COLOR_V2", "FROM_DOUYIN_CORNER", "getFROM_DOUYIN_CORNER", "LIVE_CAN_SHOW_DISLIKE", "getLIVE_CAN_SHOW_DISLIKE", "LIVE_EXTRA_TOP_MARGIN", "getLIVE_EXTRA_TOP_MARGIN", "LIVE_PREVIEW_IN_FULL_SCREEN", "getLIVE_PREVIEW_IN_FULL_SCREEN", "LIVE_TAG_BG_COLOR", "getLIVE_TAG_BG_COLOR", "LIVE_TAG_CORNER", "getLIVE_TAG_CORNER", "LIVE_TIP_TEXT_COLOR", "getLIVE_TIP_TEXT_COLOR", "SHOW_AVATAR", "getSHOW_AVATAR", "SMOOTH_ENTER", "getSMOOTH_ENTER", "adRawString", "canShowAvatar", "", "dislikeCallback", "Lkotlin/Function0;", "", "dynamicLabel", "Lcom/bytedance/android/livesdkapi/depend/model/live/LabelInfo;", "enterFromMerge", "enterMethod", "fakeRoomInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "guide_annim", "isInLinkMode", "isInPreviewLayout", "()Z", "setInPreviewLayout", "(Z)V", "isPresenting", "setPresenting", "isSelfEvent", "lastList", "", "Lcom/bytedance/android/livesdkapi/model/SeiRegion;", "linkCount", "mAudioLiveManager", "Lcom/bytedance/android/livesdk/preview/audio/AudioLivePreviewManager;", "mAutoEnterTime", "", "mBottomContainer", "mCanAutoEnter", "mCanShowDislike", "mCoverView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mCustomBottomView", "Landroid/view/View;", "mDislikeDialog", "Lcom/bytedance/android/livesdk/dislike/DislikeBottomDialog;", "mDivideLineLeft", "mDivideLineRight", "mFullscreen", "mGradualBottomView", "mIsCountDownState", "mIsLeaveForInnerLive", "mIsLiveStateChange", "mIvAutoEnterImage", "mLabel", "mLiveAlive", "mLiveAnimContainer", "Landroid/widget/LinearLayout;", "mLiveExtraTopMargin", "mLiveHeadCoverView", "Lcom/bytedance/lighten/loader/SmartImageView;", "mLiveIcon", "mLiveIconBg", "mLiveIconContainer", "mLiveIconTagContainer", "Landroid/view/ViewGroup;", "mLiveIconTxt", "Landroid/widget/TextView;", "mLiveLabel", "mLivePlayingAnimView", "Lcom/airbnb/lottie/LottieAnimationView;", "mLiveTips", "mLlLiveBottomContainer", "mLlTipsContainer", "mLogAutoEnterShow", "mNameTxt", "mPlayerView", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerView;", "mPlayerViewContainer", "mQueryInterval", "mRlAutoEnterContainer", "Landroid/widget/RelativeLayout;", "mRoomArgs", "mRoomStruct", "getMRoomStruct", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoomStruct", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "mRootView", "mSaveHeight", "mSaveWidth", "mSmoothEnterEnable", "mStartCheckTime", "mStartPlayTime", "mStartShowTime", "mTipAnimatorSet", "Landroid/animation/AnimatorSet;", "mTitleTxt", "mTvAutoEnterCancel", "mTvAutoEnterTip", "mVideoTalkPreviewManager", "Lcom/bytedance/android/livesdk/preview/video/VideoTalkPreviewManager;", "mViewDivideLine", "playerClient", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "positionInLayout", "getPositionInLayout", "()I", "setPositionInLayout", "(I)V", "previewTagModel", "Lcom/bytedance/android/live/base/model/preview/PreviewTagModel;", "seiHelper", "Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "adjustLinkMode", "bottomMarginLow", "bottomMarginHigh", "height", "adjustLiveContainerSize", "width", "adjustTextureViewLink", "isLink", "animateTips", "seconds", "autoGuide", "bindData", "bindTitle", "roomStruct", "cancelAllTimer", "cancelAutoEnterGuide", "negative", "changeStateByVersion", "version", "checkLiveAlive", "closeDialog", "enterRoom", "isAutoEnter", "fetchRoomData", "roomId", "getBottom", "", "playerWidth", "playerHeight", "streamWidth", "streamHeight", "region", "getCommonLogMap", "", "getDurationTime", "getExtra", "getRoomId", "getView", "handleCustomLayout", "initLiveTag", "isPlaying", "isVersionSupported", "ver", "loadWebpImage", "imageUrl", "logAudience", "logAutoEnter", "logAutoEnterGuideClicked", "isCancelClicked", "logAutoEnterGuideScrolled", "logAutoEnterGuideShow", "logDialogShow", "logDislikeClicked", "room", "logLiveDuration", "logLiveNotAlive", "logLiveShow", "logLiveStreamPlay", "logNewGuideClick", "logNewGuideShow", "makeCustomDrawable", "Landroid/graphics/drawable/GradientDrawable;", "radius", "", "color", "onCountDown", "onLinkUserCount", "seiLayout", "onOnlineListChangeBySei", "onSeiUpdated", "sei", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "onShow", "onTalkStateUpdated", "ids", "", "isTalking", "", "([Ljava/lang/String;[Z)V", "packColor", "alpha", "rbg", "registerPlayerEvent", "owner", "Landroidx/lifecycle/LifecycleOwner;", "release", "resetGuideViews", "setCustomBottomView", "view", "setDynamicLabel", Api.COL_LABEL, "setExtra", "bundle", "setMute", "mute", "setOnDislikeCallback", "callback", "Lcom/bytedance/android/live/base/api/callback/EmptyCallbackWrapper;", "showDislike", "startCheckLiveState", "stopPullStream", IPerformanceManager.MODULE_STREAM, "roomStr", "tryPullStream", "updateAGBWithAnim", "updateLayoutParam", "update", "Lkotlin/Function1;", "Landroid/view/ViewGroup$MarginLayoutParams;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.preview.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LivePreviewCoverView extends FrameLayout implements a.a, c.a, ILivePreviewCoverView {
    public static final a a = new a(null);
    private final View A;
    private final LottieAnimationView B;
    private final LinearLayout C;
    private final TextView D;
    private final LinearLayout E;
    private final LinearLayout F;
    private final SmartImageView G;
    private final HSImageView H;
    private final TextView I;
    private final TextView J;
    private final View K;
    private final RelativeLayout L;
    private ILivePlayerClient M;
    private Room N;
    private com.bytedance.android.live.liveinteract.api.c_.f O;
    private final AudioLivePreviewManager P;
    private final VideoTalkPreviewManager Q;
    private boolean R;
    private long S;
    private long T;
    private boolean U;
    private int V;
    private int W;
    private boolean aA;
    private Room aB;
    private String aC;
    private boolean aD;
    private int aE;
    private String aF;
    private List<? extends SeiRegion> aG;
    private int aH;
    private boolean aI;
    private AnimatorSet aJ;
    private final LiveMetricsParams aK;
    private final Bundle aL;
    private boolean aa;
    private boolean ab;
    private Bundle ac;
    private LabelInfo ad;
    private Function0<kotlin.ab> ae;
    private boolean af;
    private com.bytedance.android.livesdk.dislike.b ag;
    private View ah;
    private final String ai;
    private final String aj;
    private final String ak;
    private final String al;
    private final String am;
    private final String an;
    private final String ao;
    private final String ap;
    private final String aq;
    private final String ar;
    private final String as;
    private final String at;
    private final String au;
    private final String av;
    private boolean aw;
    private boolean ax;
    private boolean ay;
    private int az;
    private boolean b;
    private long c;
    private long d;
    private boolean e;
    private boolean f;
    private long g;
    private String h;
    private String i;
    private PreviewTagModel j;
    private LabelInfo k;
    private final ViewGroup l;
    private final ViewGroup m;
    private LivePlayerView n;
    private final HSImageView o;
    private final TextView p;
    private final TextView q;
    private final FrameLayout r;
    private final View s;
    private final ViewGroup t;
    private final TextView u;
    private final HSImageView v;
    private final HSImageView w;
    private final LinearLayout x;
    private final TextView y;
    private final View z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$ad */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ad implements ValueAnimator.AnimatorUpdateListener {
        public static final ad a = new ad();

        ad() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        }
    }

    public LivePreviewCoverView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null, null, null, 0, 30, null);
    }

    public LivePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), liveMetricsParams, null, null, 0, 28, null);
    }

    public LivePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams, Bundle bundle) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), liveMetricsParams, bundle, null, 0, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
    }

    private final void q() {
    }

    public final int a(float f2, int i2) {
        return (((int) (f2 * 255)) << 24) | (i2 & 16777215);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/lifecycle/LifecycleOwner;", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$stream$3$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$aa */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class aa extends kotlin.jvm.internal.m implements Function1<LifecycleOwner, kotlin.ab> {
        aa() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LifecycleOwner) ZeusTransformUtils.preCheckCast(obj, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(lifecycleOwner2, "it");
            LivePreviewCoverView.a(LivePreviewCoverView.this, lifecycleOwner2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "aLong", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d<T> implements Consumer<Long> {
        public static final d a = new d();

        d() {
        }

        public final void a(long j) {
        }

        public /* synthetic */ void accept(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$bindData$1$1$1", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ PreviewAnchorModel a;
        final /* synthetic */ LivePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(PreviewAnchorModel previewAnchorModel, LivePreviewCoverView livePreviewCoverView) {
            super(1);
            this.a = previewAnchorModel;
            this.b = livePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.topMargin);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$bindData$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f extends kotlin.jvm.internal.m implements Function1<View, kotlin.ab> {
        f() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((View) ZeusTransformUtils.preCheckCast(obj, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(View view) {
            kotlin.jvm.internal.l.d(view, "it");
            LivePreviewCoverView.this.b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$bindTitle$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ PreviewAnchorModel a;
        final /* synthetic */ LivePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(PreviewAnchorModel previewAnchorModel, LivePreviewCoverView livePreviewCoverView) {
            super(1);
            this.a = previewAnchorModel;
            this.b = livePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.bottomMargin);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class k<T> implements Consumer<com.bytedance.android.live.network.response.d<Room>> {
        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<Room> dVar) {
            LivePreviewCoverView.this.aB = dVar != null ? (Room) ZeusTransformUtils.preCheckCast(dVar.data, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            Room room = LivePreviewCoverView.this.aB;
            if (room != null) {
                LivePreviewCoverView.this.stream(room);
                LivePreviewCoverView.this.onShow();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$handleCustomLayout$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class l extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ DouyinLabelModel a;
        final /* synthetic */ LivePreviewCoverView b;
        final /* synthetic */ GradientDrawable c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(DouyinLabelModel douyinLabelModel, LivePreviewCoverView livePreviewCoverView, GradientDrawable gradientDrawable) {
            super(1);
            this.a = douyinLabelModel;
            this.b = livePreviewCoverView;
            this.c = gradientDrawable;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.leftMargin);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$handleCustomLayout$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class m extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ DouyinLabelModel a;
        final /* synthetic */ LivePreviewCoverView b;
        final /* synthetic */ GradientDrawable c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(DouyinLabelModel douyinLabelModel, LivePreviewCoverView livePreviewCoverView, GradientDrawable gradientDrawable) {
            super(1);
            this.a = douyinLabelModel;
            this.b = livePreviewCoverView;
            this.c = gradientDrawable;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.height = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.height);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$handleCustomLayout$2$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class n extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ RoomGuideModel a;
        final /* synthetic */ LivePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(RoomGuideModel roomGuideModel, LivePreviewCoverView livePreviewCoverView) {
            super(1);
            this.a = roomGuideModel;
            this.b = livePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.buttonMargin);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$handleCustomLayout$2$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class o extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ RoomGuideModel a;
        final /* synthetic */ LivePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(RoomGuideModel roomGuideModel, LivePreviewCoverView livePreviewCoverView) {
            super(1);
            this.a = roomGuideModel;
            this.b = livePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.iconMargin);
            marginLayoutParams.rightMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.rightMargin);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$handleCustomLayout$2$3"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class p extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ RoomGuideModel a;
        final /* synthetic */ LivePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(RoomGuideModel roomGuideModel, LivePreviewCoverView livePreviewCoverView) {
            super(1);
            this.a = roomGuideModel;
            this.b = livePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.height = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.height);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/base/model/live/DislikeResult;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$logDialogShow$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class r<T> implements Consumer<com.bytedance.android.live.network.response.d<DislikeResult>> {
        r() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<DislikeResult> dVar) {
            Function0 function0 = LivePreviewCoverView.this.ae;
            if (function0 != null) {
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_dislike_preview_success_douyin, "string", "ttlive_dislike_preview_success_douyin"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "t", "", "accept", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$logDialogShow$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class s<T> implements Consumer<Throwable> {
        s() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LivePreviewCoverView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "size", "Lkotlin/Pair;", "", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class t<T> implements Observer<kotlin.n<? extends Integer, ? extends Integer>> {
        t() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((kotlin.n) ZeusTransformUtils.preCheckCast(obj, kotlin.n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(kotlin.n<Integer, Integer> nVar) {
            if (nVar != null) {
                LivePreviewCoverView.this.V = ((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                LivePreviewCoverView.this.W = ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                LivePreviewCoverView.this.a(((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "data", "", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class u<T> implements Observer<String> {
        u() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(String str) {
            if (str != null) {
                com.bytedance.android.live.liveinteract.api.c_.f fVar = LivePreviewCoverView.this.O;
                if (fVar != null) {
                    fVar.a(str);
                }
                if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    try {
                        if (!new JSONObject(str).has("app_data") && LivePreviewCoverView.this.aH > 0) {
                            LivePreviewCoverView.this.aH = 0;
                            LivePreviewCoverView livePreviewCoverView = LivePreviewCoverView.this;
                            livePreviewCoverView.a(livePreviewCoverView.aH, new int[]{0, 0, 0});
                        }
                    } catch (JSONException unused) {
                    }
                }
                LivePreviewCoverView.this.Q.a(str);
                LivePreviewCoverView.this.P.a(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "playing", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class v<T> implements Observer<Boolean> {
        v() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LivePreviewCoverView.this.d = System.currentTimeMillis();
            LivePreviewCoverView.this.p();
            if (LivePreviewCoverView.this.getAb()) {
                LivePreviewCoverView.j(LivePreviewCoverView.this).getClient().unmute();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "complete", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class w<T> implements Observer<Boolean> {
        w() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LivePreviewCoverView.this.aa = true;
            LivePreviewCoverView.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$resetGuideViews$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class x extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
        final /* synthetic */ PreviewEndModel a;
        final /* synthetic */ LivePreviewCoverView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(PreviewEndModel previewEndModel, LivePreviewCoverView livePreviewCoverView) {
            super(1);
            this.a = previewEndModel;
            this.b = livePreviewCoverView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            kotlin.jvm.internal.l.d(marginLayoutParams, "it");
            marginLayoutParams.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.margin);
            marginLayoutParams.rightMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.margin);
        }
    }

    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class y extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ EmptyCallbackWrapper a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(EmptyCallbackWrapper emptyCallbackWrapper) {
            super(0);
            this.a = (EmptyCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(emptyCallbackWrapper, EmptyCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            EmptyCallbackWrapper emptyCallbackWrapper = this.a;
            if (emptyCallbackWrapper != null) {
                emptyCallbackWrapper.invoke();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$showDislike$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$z */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class z extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        z() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            LivePreviewCoverView.this.y();
        }
    }

    public static final /* synthetic */ void a(LivePreviewCoverView livePreviewCoverView, View view, Function1 function1) {
        livePreviewCoverView.a(view, (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static final /* synthetic */ void a(LivePreviewCoverView livePreviewCoverView, LifecycleOwner lifecycleOwner) {
        livePreviewCoverView.a((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static final /* synthetic */ LivePlayerView j(LivePreviewCoverView livePreviewCoverView) {
        LivePlayerView livePlayerView = livePreviewCoverView.n;
        if (livePlayerView == null) {
            kotlin.jvm.internal.l.c("mPlayerView");
        }
        return livePlayerView;
    }

    public /* synthetic */ LivePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams, Bundle bundle, AttributeSet attributeSet, int i2, int i3, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i3 & 2) != 0 ? new LiveMetricsParams(EnterFromMerge.HOMEPAGE_HOT, EnterMethod.LIVE_CELL) : liveMetricsParams, (i3 & 4) != 0 ? new Bundle() : bundle, (i3 & 8) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i3 & 16) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LivePreviewCoverView(android.content.Context r9, com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams r10, android.os.Bundle r11, android.util.AttributeSet r12, int r13) {
        /*
            Method dump skipped, instructions count: 1441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.preview.LivePreviewCoverView.<init>(android.content.Context, com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams, android.os.Bundle, android.util.AttributeSet, int):void");
    }

    /* renamed from: getMRoomStruct, reason: from getter */
    public final Room getN() {
        return this.N;
    }

    public final void setMRoomStruct(Room room) {
        this.N = room;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAb() {
        return this.ab;
    }

    public final void setPresenting(boolean z2) {
        this.ab = z2;
    }

    /* renamed from: getBUNDLE_KEY_PREF, reason: from getter */
    public final String getAi() {
        return this.ai;
    }

    /* renamed from: getBOTTOM_PADDING, reason: from getter */
    public final String getAj() {
        return this.aj;
    }

    /* renamed from: getSHOW_AVATAR, reason: from getter */
    public final String getAk() {
        return this.ak;
    }

    /* renamed from: getAUTO_ENTER, reason: from getter */
    public final String getAl() {
        return this.al;
    }

    /* renamed from: getSMOOTH_ENTER, reason: from getter */
    public final String getAm() {
        return this.am;
    }

    /* renamed from: getLIVE_TIP_TEXT_COLOR, reason: from getter */
    public final String getAn() {
        return this.an;
    }

    /* renamed from: getLIVE_TAG_CORNER, reason: from getter */
    public final String getAo() {
        return this.ao;
    }

    /* renamed from: getLIVE_TAG_BG_COLOR, reason: from getter */
    public final String getAp() {
        return this.ap;
    }

    /* renamed from: getFROM_DOUYIN_CORNER, reason: from getter */
    public final String getAq() {
        return this.aq;
    }

    /* renamed from: getFROM_DOUYIN_BG_COLOR, reason: from getter */
    public final String getAr() {
        return this.ar;
    }

    /* renamed from: getFROM_DOUYIN_BG_COLOR_V2, reason: from getter */
    public final String getAs() {
        return this.as;
    }

    /* renamed from: getLIVE_EXTRA_TOP_MARGIN, reason: from getter */
    public final String getAt() {
        return this.at;
    }

    /* renamed from: getLIVE_PREVIEW_IN_FULL_SCREEN, reason: from getter */
    public final String getAu() {
        return this.au;
    }

    /* renamed from: getLIVE_CAN_SHOW_DISLIKE, reason: from getter */
    public final String getAv() {
        return this.av;
    }

    public final void setInPreviewLayout(boolean z2) {
        this.aD = z2;
    }

    /* renamed from: getPositionInLayout, reason: from getter */
    public final int getAE() {
        return this.aE;
    }

    public final void setPositionInLayout(int i2) {
        this.aE = i2;
    }

    private final void a(long j2) {
        com.bytedance.android.livesdk.chatroom.bl.e.a().a(j2, "orientation_change").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void f() {
        RoomGuideModel roomGuideModel;
        List urls;
        DouyinLabelModel douyinLabelModel;
        PreviewAnchorModel previewAnchorModel;
        Bundle bundle = this.aL;
        int intValue = (bundle != null ? Integer.valueOf(bundle.getInt(this.aj, 0)) : null).intValue();
        if (intValue > 0) {
            UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(this.E, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), -3, -3, -3, intValue);
        }
        this.aw = this.aL.getBoolean(this.ak, this.aw);
        this.ax = this.aL.getBoolean(this.al, this.ax);
        String string = this.aL.getString(this.an, "");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!(charSequence == null || charSequence.length() == 0)) {
            try {
                this.I.setTextColor(Color.parseColor(string));
            } catch (Exception unused) {
            }
        }
        Gson gson = GsonHelper.get();
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_PREVIEW_LIVE_UI_CONFIG;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PREVIEW_LIVE_UI_CONFIG");
        PreviewTagModel previewTagModel = (PreviewTagModel) ZeusTransformUtils.preCheckCast(gson.fromJson((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), PreviewTagModel.class), PreviewTagModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.j = previewTagModel;
        this.aw = (!this.aw || previewTagModel == null || (previewAnchorModel = previewTagModel.anchorModel) == null || previewAnchorModel.shouldHideAvatar) ? false : true;
        try {
            float f2 = this.aL.getFloat(this.aq, -1.0f);
            String string2 = this.aL.getString(this.ar, "");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(string2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                string2 = this.aL.getString(this.as, "");
            }
            GradientDrawable b2 = b(f2, Color.parseColor(string2));
            PreviewTagModel previewTagModel2 = this.j;
            if (previewTagModel2 != null && (douyinLabelModel = previewTagModel2.douyinLabelModel) != null) {
                if (b2 != null) {
                    b2.setColor(Color.parseColor(douyinLabelModel.backgroundColor));
                }
                if (b2 != null) {
                    b2.setCornerRadius(UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), douyinLabelModel.cornerRadius));
                }
                if (b2 != null) {
                    b2.setStroke(douyinLabelModel.borderWidth, Color.parseColor(douyinLabelModel.borderColor));
                }
                a((View) ZeusTransformUtils.preCheckCast(this.D, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new l(douyinLabelModel, this, b2), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                this.D.setTextSize(douyinLabelModel.font);
                if (douyinLabelModel.fontMediumWight) {
                    this.D.setTypeface(Typeface.defaultFromStyle(1));
                }
                a((View) ZeusTransformUtils.preCheckCast(this.t, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new m(douyinLabelModel, this, b2), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (b2 != null) {
                this.D.setBackground((Drawable) ZeusTransformUtils.preCheckCast(b2, Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } catch (Exception unused2) {
        }
        try {
            PreviewTagModel previewTagModel3 = this.j;
            if (previewTagModel3 != null && (roomGuideModel = previewTagModel3.roomGuideModel) != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), roomGuideModel.cornerRadius));
                gradientDrawable.setStroke((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), roomGuideModel.borderWidth), Color.parseColor("#33FFFFFF"));
                gradientDrawable.setColor(Color.parseColor("#00FFFFFF"));
                this.I.setTextSize(roomGuideModel.font);
                ImageModel imageModel = roomGuideModel.icon;
                if (imageModel != null && (urls = imageModel.getUrls()) != null && (!((Collection) ZeusTransformUtils.preCheckCast(urls, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
                    ImageModel imageModel2 = roomGuideModel.icon;
                    kotlin.jvm.internal.l.b(imageModel2, "icon");
                    Object obj = imageModel2.getUrls().get(0);
                    kotlin.jvm.internal.l.b(obj, "icon.urls[0]");
                    this.aF = (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                a((View) ZeusTransformUtils.preCheckCast(this.I, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new n(roomGuideModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                a((View) ZeusTransformUtils.preCheckCast(this.F, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new o(roomGuideModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                a((View) ZeusTransformUtils.preCheckCast(this.L, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new p(roomGuideModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                this.L.setBackground((Drawable) ZeusTransformUtils.preCheckCast(gradientDrawable, Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } catch (Exception unused3) {
        }
        PreviewTagModel previewTagModel4 = this.j;
        if (previewTagModel4 != null) {
            int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 12.0f);
            int dip2Px2 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), previewTagModel4.leftMargin);
            this.E.setPadding(dip2Px2, dip2Px, dip2Px2, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), previewTagModel4.bottomMargin));
        }
        PreviewTagModel previewTagModel5 = this.j;
        if (previewTagModel5 != null) {
            PreviewAnchorModel previewAnchorModel2 = previewTagModel5.anchorModel;
        }
    }

    private final void a(View view, Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        function12.invoke((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        view.requestLayout();
    }

    private final GradientDrawable b(float f2, int i2) {
        if (f2 < 0 || i2 < 0) {
            return null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f2);
        gradientDrawable.setColor(i2);
        return gradientDrawable;
    }

    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/preview/LivePreviewCoverView$loadWebpImage$controllerListener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFinalImageSet", "", "id", "", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class q extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        q() {
        }

        @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                    com.facebook.fresco.animation.b.a aVar = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class) ? null : animatable2, com.facebook.fresco.animation.b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (aVar != null) {
                        aVar.a((com.facebook.fresco.animation.a.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.drawsomething.g(((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(), CongestionController.MAX_REQUEST_FREQUENCY_REALTIME), com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        this.H.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(str).c(true), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new q(), com.facebook.drawee.b.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o(), com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        if (System.currentTimeMillis() - this.S < this.T) {
            return;
        }
        this.S = System.currentTimeMillis();
        j();
    }

    private final void h() {
        SpliceLabel spliceLabel;
        try {
            LabelInfo labelInfo = this.k;
            if (labelInfo != null && (spliceLabel = labelInfo.spliceabel) != null) {
                this.u.setText((CharSequence) ZeusTransformUtils.preCheckCast(spliceLabel.text, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                this.u.setTextColor(Color.parseColor(spliceLabel.text_color));
                if (spliceLabel.icon_image != null) {
                    this.w.setVisibility(0);
                    com.bytedance.android.live.core.utils.x.a(spliceLabel.icon_image).a(true).a(this.w);
                } else {
                    this.w.setVisibility(8);
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(spliceLabel.background_color, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(Color.parseColor(spliceLabel.background_color));
                    gradientDrawable.setCornerRadius(an.a(3.0f));
                    this.v.setBackground((Drawable) ZeusTransformUtils.preCheckCast(gradientDrawable, Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } else if (spliceLabel.background_image != null) {
                    com.bytedance.android.live.core.utils.x.a(spliceLabel.background_image).a(this.v);
                } else {
                    this.x.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.bg_btn_live_icon_tag, "drawable", "bg_btn_live_icon_tag"));
                }
            }
            LabelInfo labelInfo2 = this.k;
            if ((labelInfo2 != null ? labelInfo2.spliceabel : null) == null) {
                this.w.setVisibility(8);
                this.x.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.bg_btn_live_icon_tag, "drawable", "bg_btn_live_icon_tag"));
            }
            PreviewTagModel previewTagModel = this.j;
            if (previewTagModel == null || !previewTagModel.liveLabelIsMediumWeight) {
                return;
            }
            this.u.setTypeface(Typeface.defaultFromStyle(1));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        PreviewAnchorModel previewAnchorModel;
        Room room = this.N;
        if (room != null) {
            this.P.a(room, this.b);
            this.Q.a(room, this.b);
            if (this.ah == null) {
                a(room);
            }
            this.r.setVisibility(0);
            User owner = room.getOwner();
            kotlin.jvm.internal.l.b(owner, "it.owner");
            if (owner.getAvatarThumb() != null && this.ah == null && this.aw) {
                this.G.setVisibility(0);
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(this.G, ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                User owner2 = room.getOwner();
                kotlin.jvm.internal.l.b(owner2, "it.owner");
                com.bytedance.android.livesdk.chatroom.n.x.a(imageView, owner2.getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            } else {
                this.G.setVisibility(8);
            }
            if (this.ah == null) {
                if (this.aw) {
                    TextView textView = this.p;
                    User owner3 = room.getOwner();
                    kotlin.jvm.internal.l.b(owner3, "it.owner");
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner3.getRealNickName(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } else {
                    TextView textView2 = this.p;
                    StringBuilder sb = new StringBuilder();
                    sb.append('@');
                    User owner4 = room.getOwner();
                    kotlin.jvm.internal.l.b(owner4, "it.owner");
                    sb.append(owner4.getRealNickName());
                    textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                this.p.setVisibility(0);
            } else {
                this.p.setVisibility(8);
            }
            PreviewTagModel previewTagModel = this.j;
            if (previewTagModel != null && (previewAnchorModel = previewTagModel.anchorModel) != null) {
                this.p.setTextSize(previewAnchorModel.nameLabelFont);
                a((View) ZeusTransformUtils.preCheckCast(this.t, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new e(previewAnchorModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            bx.a(this, (Function1) ZeusTransformUtils.preCheckCast(new f(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (this.af) {
                setOnLongClickListener((View.OnLongClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnLongClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            ImageModel cover = room.getCover();
            if (this.b) {
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(room.videoFeedTag, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!(charSequence == null || charSequence.length() == 0)) {
                    kotlin.jvm.internal.l.a(room.videoFeedTag, ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_living, "string", "ttlive_living")));
                }
                this.y.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_click_enter_live_room, "string", "ttlive_click_enter_live_room")), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                this.B.setVisibility(0);
                this.t.setVisibility(0);
            } else {
                this.t.setVisibility(8);
                this.y.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_finished, "string", "ttlive_live_finished")), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                LivePlayerView livePlayerView = this.n;
                if (livePlayerView == null) {
                    kotlin.jvm.internal.l.c("mPlayerView");
                }
                livePlayerView.setVisibility(8);
                this.B.setVisibility(8);
            }
            this.o.post((Runnable) ZeusTransformUtils.preCheckCast(new h(room.background, cover, this), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a(0, 0, 0, 0);
            j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$bindData$1$3"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements View.OnLongClickListener {
        g() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (LivePreviewCoverView.this.getN() == null) {
                return false;
            }
            LivePreviewCoverView.this.x();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$bindData$1$4"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h implements Runnable {
        final /* synthetic */ ImageModel a;
        final /* synthetic */ ImageModel b;
        final /* synthetic */ LivePreviewCoverView c;

        h(ImageModel imageModel, ImageModel imageModel2, LivePreviewCoverView livePreviewCoverView) {
            this.a = imageModel;
            this.b = imageModel2;
            this.c = livePreviewCoverView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.c.Q.getF()) {
                return;
            }
            if (this.a != null) {
                ImageModel imageModel = new ImageModel();
                imageModel.mUrls = this.a.getUrls();
                imageModel.mUri = this.a.getUri();
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.c.o, imageModel, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, 0.0f, null), com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            float screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) / UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (this.b != null) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.c.o, this.b, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(2, screenWidth, null), com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("res://");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(context, "context");
            sb.append(context.getPackageName());
            sb.append("/");
            sb.append(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_default_bg, "drawable", "ttlive_ic_live_default_bg"));
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.c.o, sb.toString(), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, screenWidth, null), com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void j() {
        com.bytedance.android.livesdk.al.e k2;
        Room room = this.N;
        if (room == null || (k2 = com.bytedance.android.livesdk.al.h.k()) == null) {
            return;
        }
        k2.a(room.getId(), "preview_status_check", (ICheckRoomStatusCallback) ZeusTransformUtils.preCheckCast(new j(), ICheckRoomStatusCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/preview/LivePreviewCoverView$checkLiveAlive$1$1", "Lcom/bytedance/android/livesdkapi/service/ICheckRoomStatusCallback;", "onFailed", "", "onSuccess", "alive", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j implements ICheckRoomStatusCallback {
        @Override // com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback
        public void onFailed() {
        }

        j() {
        }

        @Override // com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback
        public void onSuccess(boolean z) {
            if (z != LivePreviewCoverView.this.b) {
                LivePreviewCoverView.this.b = z;
                if (LivePreviewCoverView.this.aa && !z) {
                    LivePreviewCoverView.this.aa = false;
                }
                LivePreviewCoverView.this.i();
            }
            if (z) {
                return;
            }
            LivePreviewCoverView.this.m();
            LivePreviewCoverView.this.r();
            LivePreviewCoverView.j(LivePreviewCoverView.this).release();
            LivePreviewCoverView.j(LivePreviewCoverView.this).setVisibility(8);
            Room n = LivePreviewCoverView.this.getN();
            if (n != null) {
                com.bytedance.android.live.base.b_.a aVar = new com.bytedance.android.live.base.b_.a();
                aVar.b = n.getOwnerUserId();
                aVar.a = n.getId();
                aVar.c = true;
                LivePreviewCoverView.this.U = true;
            }
        }
    }

    private final void a(Room room) {
        String title;
        PreviewAnchorModel previewAnchorModel;
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room.getTitle(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            title = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_title_default, "string", "ttlive_live_title_default"));
        } else {
            title = room.getTitle();
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room.contentTag, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            this.q.setText((CharSequence) ZeusTransformUtils.preCheckCast(title + " #" + room.contentTag, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            this.q.setText((CharSequence) ZeusTransformUtils.preCheckCast(title, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        PreviewTagModel previewTagModel = this.j;
        if (previewTagModel != null && (previewAnchorModel = previewTagModel.anchorModel) != null) {
            try {
                this.q.setTextSize(previewAnchorModel.titleFont);
                this.q.setTextColor(Color.parseColor(previewAnchorModel.titleColor));
                a((View) ZeusTransformUtils.preCheckCast(this.q, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new i(previewAnchorModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (previewAnchorModel.titleSingleLine) {
                    this.q.setMaxLines(1);
                }
            } catch (Exception e2) {
                Logger.e(e2.getMessage());
            }
        }
        this.q.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, int i3) {
        if (!this.R && i2 > 0 && i3 > 0) {
            LivePlayerView livePlayerView = this.n;
            if (livePlayerView == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            ViewGroup.LayoutParams layoutParams = livePlayerView.getLayoutParams();
            if (layoutParams == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            float screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) / UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (i2 > i3) {
                marginLayoutParams.width = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                marginLayoutParams.height = (int) (marginLayoutParams.width * (i3 / i2));
                marginLayoutParams.topMargin = ay.b(124.0f) + this.az;
                LivePlayerView livePlayerView2 = this.n;
                if (livePlayerView2 == null) {
                    kotlin.jvm.internal.l.c("mPlayerView");
                }
                livePlayerView2.getRenderView().setScaleType(0);
            } else if (screenWidth >= 0.6666667f) {
                marginLayoutParams.height = UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                marginLayoutParams.width = (int) ((marginLayoutParams.height * i2) / i3);
                marginLayoutParams.topMargin = 0;
                LivePlayerView livePlayerView3 = this.n;
                if (livePlayerView3 == null) {
                    kotlin.jvm.internal.l.c("mPlayerView");
                }
                livePlayerView3.setScaleType(2);
            } else {
                marginLayoutParams.width = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = 0;
                LivePlayerView livePlayerView4 = this.n;
                if (livePlayerView4 == null) {
                    kotlin.jvm.internal.l.c("mPlayerView");
                }
                livePlayerView4.setScaleType(2);
            }
            LivePlayerView livePlayerView5 = this.n;
            if (livePlayerView5 == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            livePlayerView5.getRenderView().setVideoSize(i2, i3);
            LivePlayerView livePlayerView6 = this.n;
            if (livePlayerView6 == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            View selfView = livePlayerView6.getRenderView().getSelfView();
            if (selfView != null) {
                selfView.setTranslationX(0.0f);
            }
            LivePlayerView livePlayerView7 = this.n;
            if (livePlayerView7 == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            ViewGroup.LayoutParams layoutParams2 = livePlayerView7.getRenderView().getLayoutParams();
            if (layoutParams2 == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).gravity = 17;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(marginLayoutParams, FrameLayout.LayoutParams.class) ? null : marginLayoutParams, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (layoutParams3 != null) {
                layoutParams3.gravity = 1;
            }
            LivePlayerView livePlayerView8 = this.n;
            if (livePlayerView8 == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            livePlayerView8.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public void a(int i2, int[] iArr) {
        if (iArr != null) {
            if (!(iArr.length >= 3)) {
                iArr = null;
            }
            if (iArr != null) {
                a(i2, iArr[0], iArr[1], iArr[2]);
            }
        }
    }

    private final void a(int i2, int i3, int i4, int i5) {
        LivePlayerView livePlayerView = this.n;
        if (livePlayerView == null) {
            kotlin.jvm.internal.l.c("mPlayerView");
        }
        ViewGroup.LayoutParams layoutParams = livePlayerView.getLayoutParams();
        if (layoutParams == null) {
            throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i2 == 0) {
            this.R = false;
            marginLayoutParams.topMargin = 0;
        } else if (i2 == 1) {
            this.R = true;
            marginLayoutParams.topMargin = this.W < this.V ? ay.b(124.0f) + this.az : 0;
        } else if (i2 == 2) {
            this.R = true;
            marginLayoutParams.topMargin = this.W < this.V ? ay.b(124.0f) + this.az : 0;
        }
        if (i2 > 0) {
            q();
        }
        LivePlayerView livePlayerView2 = this.n;
        if (livePlayerView2 == null) {
            kotlin.jvm.internal.l.c("mPlayerView");
        }
        livePlayerView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void stream(String roomStr) {
        String str;
        kotlin.jvm.internal.l.d(roomStr, "roomStr");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(roomStr, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && this.aB != null) {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_DEMO_FETCH_ROOM_ENABLE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_DEMO_FETCH_ROOM_ENABLE");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…O_FETCH_ROOM_ENABLE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                Room room = this.aB;
                if (room == null) {
                    kotlin.jvm.internal.l.a();
                }
                stream(room);
                return;
            }
        }
        JsonObject jsonObject = (JsonObject) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(roomStr, JsonObject.class), JsonObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jsonObject != null) {
            Room room2 = (Room) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson((JsonElement) ZeusTransformUtils.preCheckCast(jsonObject, JsonElement.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Room.class), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(room2, "room");
            JsonElement jsonElement = jsonObject.get(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID);
            if (jsonElement == null || (str = jsonElement.getAsString()) == null) {
                str = "";
            }
            room2.setRequestId(str);
            if (room2.isPullUrlValid()) {
                stream(room2);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePreviewCoverView
    public void stream(Room room) {
        Room room2;
        kotlin.jvm.internal.l.d(room, "room");
        this.N = room;
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.aC, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            Room room3 = this.N;
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room3 != null ? room3.adRawString : null, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && (room2 = this.N) != null) {
                room2.adRawString = this.aC;
            }
        }
        this.O = new com.bytedance.android.live.liveinteract.api.c_.f((a.a) ZeusTransformUtils.preCheckCast(this, a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ILivePlayerClient iLivePlayerClient = this.M;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.release();
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(context, "context");
        ILivePlayerScene preview = LivePlayerScene.INSTANCE.getPREVIEW();
        String valueOf = String.valueOf(getRoomId());
        boolean z2 = this.e;
        LivePlayerView livePlayerView = new LivePlayerView(context, new LivePlayerConfig(preview, valueOf, null, z2, null, false, false, z2 ? IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW : IRenderView.RenderViewType.TEXTURE_VIEW, false, 0, false, 1908, null));
        this.n = livePlayerView;
        if (livePlayerView == null) {
            kotlin.jvm.internal.l.c("mPlayerView");
        }
        this.M = livePlayerView.getClient();
        this.m.removeAllViews();
        ViewGroup viewGroup = this.m;
        LivePlayerView livePlayerView2 = this.n;
        if (livePlayerView2 == null) {
            kotlin.jvm.internal.l.c("mPlayerView");
        }
        viewGroup.addView((View) ZeusTransformUtils.preCheckCast(livePlayerView2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.k = room.dynamicLabel;
        i();
        h();
        j();
        Room room4 = this.N;
        if (room4 != null) {
            if (!this.b) {
                return;
            }
            LiveRequest.Builder builder = new LiveRequest.Builder();
            LiveMode streamType = room4.getStreamType();
            kotlin.jvm.internal.l.b(streamType, "it.streamType");
            LiveRequest build = builder.streamType(streamType).preview(true).mute(true).build();
            build.setLegacyPullUrl(room4.buildPullUrl());
            build.setLegacySdkParams(room4.getSdkParams());
            LivePlayerView livePlayerView3 = this.n;
            if (livePlayerView3 == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            livePlayerView3.getClient().stream(build, (Function1) ZeusTransformUtils.preCheckCast(new aa(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            LivePlayerView livePlayerView4 = this.n;
            if (livePlayerView4 == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            livePlayerView4.setScaleType(2);
            a(0, 0, 0, 0);
        }
        this.P.b();
    }

    private final void a(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LivePlayerView livePlayerView = this.n;
        if (livePlayerView == null) {
            kotlin.jvm.internal.l.c("mPlayerView");
        }
        IRoomEventHub eventHub = livePlayerView.getClient().getEventHub();
        eventHub.getVideoSizeChanged().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new t(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getSeiUpdate().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new u(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlaying().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new v(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlayComplete().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new w(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void onShow() {
        if (this.f && this.g > 0 && this.ax) {
            if (System.currentTimeMillis() - this.g < 3000) {
                com.bytedance.android.livesdk.preview.c.a().b(getRoomId());
            }
            this.g = 0L;
        }
        this.f = false;
        this.ay = false;
        if (this.N != null) {
            this.ab = true;
            this.r.setVisibility(0);
            this.r.setAlpha(1.0f);
            LivePlayerView livePlayerView = this.n;
            if (livePlayerView == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            livePlayerView.setVisibility(0);
            LivePlayerView livePlayerView2 = this.n;
            if (livePlayerView2 == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            livePlayerView2.getClient().unmute();
            this.R = false;
            this.B.resumeAnimation();
            this.c = System.currentTimeMillis();
            o();
            LiveAdHelper.a.a(this.N, Integer.valueOf(this.aE));
            m();
            if (this.b) {
                s();
                if (this.ax) {
                    com.bytedance.android.livesdk.preview.c.a().a((c.a) ZeusTransformUtils.preCheckCast(this, c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
            k();
        }
    }

    public final void setMute(boolean mute) {
        if (this.N != null) {
            try {
                if (mute) {
                    LivePlayerView livePlayerView = this.n;
                    if (livePlayerView == null) {
                        kotlin.jvm.internal.l.c("mPlayerView");
                    }
                    livePlayerView.getClient().mute();
                    return;
                }
                LivePlayerView livePlayerView2 = this.n;
                if (livePlayerView2 == null) {
                    kotlin.jvm.internal.l.c("mPlayerView");
                }
                livePlayerView2.getClient().unmute();
            } catch (Exception e2) {
                com.bytedance.android.live.core.b_.a.b("LivePreviewCoverView", "setMute:" + mute, (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    private final void k() {
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.intervalRange(0L, 0L, 5L, 0L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnComplete((Action) ZeusTransformUtils.preCheckCast(new c(), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((View) ZeusTransformUtils.preCheckCast(this, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ObservableConverter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.bytedance.android.live.core.rxutils.autodispose.y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements Action {
        c() {
        }

        public final void run() {
            if (Build.VERSION.SDK_INT >= 21) {
                LivePreviewCoverView.this.l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        RoomGuideModel roomGuideModel;
        PreviewTagModel previewTagModel = this.j;
        if (previewTagModel == null || (roomGuideModel = previewTagModel.roomGuideModel) == null) {
            return;
        }
        Drawable background = this.L.getBackground();
        if (background == null) {
            throw new kotlin.u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 0.15f);
        ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new ab(gradientDrawable, this), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(ofFloat, "valueAnimator");
        ofFloat.setDuration(300L);
        ofFloat.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.2f, 0.3f);
        ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new ac(roomGuideModel, gradientDrawable, this), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(ad.a, ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(ofFloat2, "strokeAnimator");
        ofFloat2.setDuration(300L);
        ofFloat2.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$updateAGBWithAnim$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$ab */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ab implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ GradientDrawable a;
        final /* synthetic */ LivePreviewCoverView b;

        ab(GradientDrawable gradientDrawable, LivePreviewCoverView livePreviewCoverView) {
            this.a = gradientDrawable;
            this.b = livePreviewCoverView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            GradientDrawable gradientDrawable = this.a;
            LivePreviewCoverView livePreviewCoverView = this.b;
            kotlin.jvm.internal.l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Float");
            }
            gradientDrawable.setColor(livePreviewCoverView.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue(), -1));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$updateAGBWithAnim$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$ac */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ac implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ RoomGuideModel a;
        final /* synthetic */ GradientDrawable b;
        final /* synthetic */ LivePreviewCoverView c;

        ac(RoomGuideModel roomGuideModel, GradientDrawable gradientDrawable, LivePreviewCoverView livePreviewCoverView) {
            this.a = roomGuideModel;
            this.b = gradientDrawable;
            this.c = livePreviewCoverView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            GradientDrawable gradientDrawable = this.b;
            int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.borderWidth);
            LivePreviewCoverView livePreviewCoverView = this.c;
            kotlin.jvm.internal.l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue != null) {
                gradientDrawable.setStroke(dip2Px, livePreviewCoverView.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue(), -1));
                return;
            }
            throw new kotlin.u("null cannot be cast to non-null type kotlin.Float");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        PreviewEndModel previewEndModel;
        Animatable r2;
        if (this.b) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.C, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 8);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.L, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.J, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 8);
            UIUtils.setViewVisibility(this.K, 8);
            this.I.setText(ZeusTransformUtils.mapRes(R.string.ttlive_click_enter_live_room, "string", "ttlive_click_enter_live_room"));
            a(this.aF);
            return;
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.L, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 8);
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.C, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
        com.facebook.drawee.g.a controller = this.H.getController();
        if (controller != null && (r2 = controller.r()) != null) {
            r2.stop();
        }
        PreviewTagModel previewTagModel = this.j;
        if (previewTagModel == null || (previewEndModel = previewTagModel.endModel) == null) {
            return;
        }
        this.y.setTextSize(previewEndModel.font);
        a((View) ZeusTransformUtils.preCheckCast(this.y, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super ViewGroup.MarginLayoutParams, kotlin.ab>) ZeusTransformUtils.preCheckCast(new x(previewEndModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void release() {
        Animatable r2;
        v();
        this.ay = false;
        r();
        this.ab = false;
        this.B.pauseAnimation();
        if (this.N != null) {
            if (!this.f) {
                LivePlayerView livePlayerView = this.n;
                if (livePlayerView == null) {
                    kotlin.jvm.internal.l.c("mPlayerView");
                }
                livePlayerView.release();
            }
            n();
            this.P.a();
            com.facebook.drawee.g.a controller = this.H.getController();
            if (controller != null && (r2 = controller.r()) != null) {
                r2.stop();
            }
            AnimatorSet animatorSet = this.aJ;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (this.f || this.g > 0) {
                return;
            }
            m();
        }
    }

    public void cancelAutoEnterGuide(boolean negative) {
        if (negative && this.J.getVisibility() == 0 && this.ax) {
            com.bytedance.android.livesdk.preview.c.a().b(getRoomId());
        }
        m();
        r();
        v();
    }

    public void setCustomBottomView(View view) {
        kotlin.jvm.internal.l.d(view, "view");
        this.ah = view;
        this.G.setVisibility(8);
        this.q.setVisibility(8);
        this.p.setVisibility(8);
        this.E.addView(view);
    }

    public void setOnDislikeCallback(EmptyCallbackWrapper callback) {
        this.ae = (Function0) ZeusTransformUtils.preCheckCast(new y((EmptyCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callback, EmptyCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Bundle getExtra() {
        Bundle bundle = this.ac;
        if (bundle != null) {
            if (bundle == null) {
                kotlin.jvm.internal.l.a();
            }
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        Room room = this.N;
        if (room != null) {
            if (room == null) {
                kotlin.jvm.internal.l.a();
            }
            bundle2.putLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID, room.getRoomId());
        }
        return bundle2;
    }

    public final void setExtra(Bundle bundle) {
        kotlin.jvm.internal.l.d(bundle, "bundle");
        this.ac = bundle;
    }

    public final void setDynamicLabel(LabelInfo label) {
        this.ad = label;
    }

    private final void n() {
        if (this.c > 0 && this.N != null) {
            Map<String, String> commonLogMap = getCommonLogMap();
            commonLogMap.put(Api.KEY_DURATION, String.valueOf(getDurationTime()));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_window_duration_v2", commonLogMap, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
            this.c = 0L;
            if (this.aD) {
                com.bytedance.android.livesdk.provider.a.a().a("preview_layout_duration_v2", commonLogMap);
            }
        }
    }

    private final void o() {
        if (this.N != null) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_show", getCommonLogMap(), LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
        }
    }

    private final long getDurationTime() {
        long currentTimeMillis = System.currentTimeMillis() - this.c;
        if (currentTimeMillis < 0) {
            return 0L;
        }
        return currentTimeMillis;
    }

    public boolean isVersionSupported(int ver) {
        b(ver);
        return ay.a(Integer.valueOf(ver), new Object[]{1, 3, 5});
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00bd, code lost:
    
        if (r1 != true) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData r18) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.preview.LivePreviewCoverView.onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData):void");
    }

    private final int[] a(int i2, int i3, int i4, int i5, SeiRegion seiRegion) {
        int[] iArr = new int[2];
        float f2 = i2 / i4;
        float f3 = i5;
        float f4 = i3 / f3;
        if (f2 <= f4) {
            f2 = f4;
        }
        seiRegion.getX();
        seiRegion.getWidth();
        double d2 = f3 * f2;
        int y2 = (int) (((1 - seiRegion.getY()) - seiRegion.getHeight()) * d2);
        seiRegion.getWidth();
        int height = (int) ((d2 * seiRegion.getHeight()) + 0.5d);
        iArr[0] = y2;
        iArr[1] = height;
        return iArr;
    }

    public void a(String[] strArr, boolean[] zArr) {
        this.Q.a(strArr, zArr);
        this.P.a(strArr, zArr);
    }

    public void b(int i2) {
        this.Q.a(i2);
        this.P.a(i2);
    }

    public void b() {
        this.P.c();
        this.Q.d();
    }

    private final void a(boolean z2) {
        LivePlayerView livePlayerView = this.n;
        if (livePlayerView == null) {
            kotlin.jvm.internal.l.c("mPlayerView");
        }
        ViewGroup.LayoutParams layoutParams = livePlayerView.getRenderView().getLayoutParams();
        if (!ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
            layoutParams = null;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (layoutParams2 != null) {
            layoutParams2.gravity = z2 ? 85 : 17;
            LivePlayerView livePlayerView2 = this.n;
            if (livePlayerView2 == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            livePlayerView2.getRenderView().setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z2) {
        Room room = this.N;
        if (room != null) {
            if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_toast_network_exception, "string", "ttlive_toast_network_exception"));
                return;
            }
            LiveAdHelper.a.b(room, Integer.valueOf(this.aE));
            if (this.ay && !z2) {
                c(false);
            }
            r();
            Bundle bundle = new Bundle();
            LivePlayerView livePlayerView = this.n;
            if (livePlayerView == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            ILivePlayerClient client = livePlayerView.getClient();
            if (this.e) {
                client.setShouldDestroy(false);
                bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_SHARE_URL, room.getMultiStreamData());
                bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_ENTER_PREVIEW_SMOOTH, true);
            } else {
                LivePlayerView livePlayerView2 = this.n;
                if (livePlayerView2 == null) {
                    kotlin.jvm.internal.l.c("mPlayerView");
                }
                livePlayerView2.release();
            }
            if (this.ax) {
                bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_LIVE_IS_AUTO_ENTER_ROOM, z2);
            }
            bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_STREAM_URL, room.buildPullUrl());
            bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_SDK_PARAMS, room.getSdkParams());
            bundle.putString("anchor_id", room.getOwnerUserId());
            Bundle bundle2 = new Bundle();
            bundle2.putString("enter_from_merge", this.h);
            bundle2.putString("enter_method", this.i);
            bundle2.putString("anchor_id", room.getOwnerUserId());
            bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, room.getRequestId());
            if (this.aA) {
                bundle.putInt(ILiveRoomPlayFragment.DESIRED_TOP_SPACE_HEIGHT, 0);
                bundle.putInt(ILiveRoomPlayFragment.EXTRA_INTERACTION_LAYER_MARGIN_TOP, this.az);
                bundle2.putInt(ILiveRoomPlayFragment.EXTRA_INTERACTION_LAYER_MARGIN_TOP, this.az);
            }
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
            bundle.putInt(ILiveRoomPlayFragment.EXTRA_STREAM_TYPE, room.getStreamType().ordinal());
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.aC, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                room.adRawString = this.aC;
            }
            String string = this.aL.getString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB);
            if (string != null) {
                bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB, string);
            }
            LiveAdHelper.a.a(bundle, room);
            TTLiveSDK.hostService().action().startLive((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), room.getId(), bundle);
            if (this.e) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
                    context = null;
                }
                Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (activity != null) {
                    activity.overridePendingTransition(0, 0);
                }
            }
            this.f = true;
        }
    }

    public final boolean c() {
        if (this.N == null) {
            return false;
        }
        LivePlayerView livePlayerView = this.n;
        if (livePlayerView == null) {
            kotlin.jvm.internal.l.c("mPlayerView");
        }
        ILivePlayerClient client = livePlayerView.getClient();
        return (client != null ? Boolean.valueOf(client.isPlaying()) : null).booleanValue();
    }

    public final void d() {
        if (this.N != null) {
            LivePlayerView livePlayerView = this.n;
            if (livePlayerView == null) {
                kotlin.jvm.internal.l.c("mPlayerView");
            }
            livePlayerView.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        if (this.ax) {
            com.bytedance.android.livesdk.preview.c.a().c(getRoomId());
        }
    }

    @Override // com.bytedance.android.livesdk.preview.c.a
    public long getRoomId() {
        Room room = this.N;
        if (room != null) {
            return room.getRoomId();
        }
        return -1L;
    }

    @Override // com.bytedance.android.livesdk.preview.c.a
    public View getView() {
        return (View) ZeusTransformUtils.preCheckCast(this, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdk.preview.c.a
    public void a(int i2) {
        if (i2 > 0) {
            if (!this.aI) {
                u();
                this.aI = true;
                c(i2);
                return;
            }
            this.L.setAlpha(1.0f);
            this.I.setText((CharSequence) ZeusTransformUtils.preCheckCast("" + i2 + "秒后进入直播间", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        if (i2 == 0 && this.b) {
            b(true);
            w();
            this.g = System.currentTimeMillis();
        }
    }

    private final void c(int i2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.L, (Property<RelativeLayout, Float>) View.ALPHA, 1.0f, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.L, (Property<RelativeLayout, Float>) View.ALPHA, 0.0f, 1.0f);
        kotlin.jvm.internal.l.b(ofFloat, "animator1");
        ofFloat.setDuration(150L);
        kotlin.jvm.internal.l.b(ofFloat2, "animator2");
        ofFloat2.setDuration(150L);
        ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(i2), Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        AnimatorSet animatorSet = new AnimatorSet();
        this.aJ = animatorSet;
        if (animatorSet != null) {
            animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        AnimatorSet animatorSet2 = this.aJ;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/preview/LivePreviewCoverView$animateTips$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ int b;

        /* compiled from: LivePreviewCoverView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/ViewGroup$MarginLayoutParams;", "invoke", "com/bytedance/android/livesdk/preview/LivePreviewCoverView$animateTips$1$onAnimationEnd$1$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.livesdk.preview.e$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class a extends kotlin.jvm.internal.m implements Function1<ViewGroup.MarginLayoutParams, kotlin.ab> {
            final /* synthetic */ RoomGuideModel a;
            final /* synthetic */ b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(RoomGuideModel roomGuideModel, b bVar) {
                super(1);
                this.a = roomGuideModel;
                this.b = bVar;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(obj, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return kotlin.ab.a;
            }

            public final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
                kotlin.jvm.internal.l.d(marginLayoutParams, "it");
                marginLayoutParams.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LivePreviewCoverView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.separatorMargin);
                marginLayoutParams.rightMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LivePreviewCoverView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.separatorMargin);
            }
        }

        b(int i) {
            this.b = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            RoomGuideModel roomGuideModel;
            LivePreviewCoverView livePreviewCoverView = LivePreviewCoverView.this;
            livePreviewCoverView.a(livePreviewCoverView.aF);
            LivePreviewCoverView.this.I.setText((CharSequence) ZeusTransformUtils.preCheckCast("" + this.b + "秒后进入直播间", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            UIUtils.setViewVisibility(LivePreviewCoverView.this.K, 0);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(LivePreviewCoverView.this.J, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
            LivePreviewCoverView.this.ay = true;
            PreviewTagModel previewTagModel = LivePreviewCoverView.this.j;
            if (previewTagModel == null || (roomGuideModel = previewTagModel.roomGuideModel) == null) {
                return;
            }
            LivePreviewCoverView livePreviewCoverView2 = LivePreviewCoverView.this;
            LivePreviewCoverView.a(livePreviewCoverView2, livePreviewCoverView2.K, (Function1) ZeusTransformUtils.preCheckCast(new a(roomGuideModel, this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final Map<String, String> getCommonLogMap() {
        Room room = this.N;
        if (room != null) {
            kotlin.n[] nVarArr = new kotlin.n[7];
            nVarArr[0] = kotlin.t.a("enter_from_merge", this.h);
            nVarArr[1] = kotlin.t.a("enter_method", this.i);
            nVarArr[2] = kotlin.t.a("anchor_id", room.getOwnerUserId());
            nVarArr[3] = kotlin.t.a(IPerformanceManager.Params.room_id, room.getIdStr());
            nVarArr[4] = kotlin.t.a(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, room.getRequestId());
            nVarArr[5] = kotlin.t.a(IPerformanceManager.Params.room_type, room.isMediaRoom() ? "media" : "normal");
            nVarArr[6] = kotlin.t.a("action_type", "click");
            Map<String, String> b2 = ak.b(nVarArr);
            String string = this.aL.getString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB);
            if (string == null) {
                string = "";
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                b2.put("enter_from_tob", string);
            }
            LiveAdHelper.a.a(b2, room);
            return b2;
        }
        return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final void s() {
        if (this.N != null) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_play_guide_show", getCommonLogMap(), LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        if (this.N != null) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_play_guide_click", getCommonLogMap(), LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
        }
    }

    private final void u() {
        if (this.N != null) {
            Map<String, String> commonLogMap = getCommonLogMap();
            commonLogMap.put("cancel_button", "1");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_play_countdown_show", commonLogMap, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(boolean z2) {
        if (this.N != null) {
            Map<String, String> commonLogMap = getCommonLogMap();
            commonLogMap.put("cancel_button", "1");
            commonLogMap.put("area", z2 ? "cancel" : "other");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_play_countdown_click", commonLogMap, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
        }
    }

    public final void e() {
        if (this.J.getVisibility() != 0 || this.N == null) {
            return;
        }
        Map<String, String> commonLogMap = getCommonLogMap();
        commonLogMap.put("cancel_button", "1");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_countdown_draw", commonLogMap, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
    }

    private final void v() {
        com.bytedance.android.livesdk.dislike.b bVar = this.ag;
        if (bVar == null || !bVar.isShowing()) {
            return;
        }
        com.bytedance.android.livesdk.dislike.b bVar2 = this.ag;
        if (bVar2 != null) {
            bVar2.dismiss();
        }
        this.ag = (com.bytedance.android.livesdk.dislike.b) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.dislike.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final void w() {
        if (this.N != null) {
            Map<String, String> commonLogMap = getCommonLogMap();
            commonLogMap.put("cancel_button", "1");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_countdown_autoplay", commonLogMap, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        m();
        r();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
            context = null;
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity != null) {
            com.bytedance.android.livesdk.dislike.b bVar = new com.bytedance.android.livesdk.dislike.b(activity, (Function0) ZeusTransformUtils.preCheckCast(new z(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.ag = bVar;
            if (bVar != null) {
                bVar.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        Room room = this.N;
        if (room != null) {
            b(room);
            ((DislikeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(DislikeApi.class), DislikeApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dislikeRoomForDouyin(room.getId(), room.getOwner().getId(), room.getRequestId(), "", this.h, this.i, "", "", "", "", 1).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new r(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new s(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void b(Room room) {
        Map<String, String> commonLogMap = getCommonLogMap();
        String log_pb = room.getLog_pb();
        if (log_pb == null) {
            log_pb = "";
        }
        commonLogMap.put(ILiveRoomPlayFragment.EXTRA_ENTER_LOG_PB, log_pb);
        commonLogMap.put("room_in_or_out", "out");
        commonLogMap.put("is_ad", "no_ad");
        if ((room != null ? room.extra : null) != null && room.extra.xiguaUid != 0) {
            commonLogMap.put(ILiveRoomPlayFragment.EXTRA_XIGUA_UID, String.valueOf(room.extra.xiguaUid));
        }
        if (room == null || room.appId != 0) {
            commonLogMap.put(ILiveRoomPlayFragment.EXTRA_APP_ID, String.valueOf((room != null ? Long.valueOf(room.appId) : null).longValue()));
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_dislike", commonLogMap, new Object[0]);
    }

    /* compiled from: LivePreviewCoverView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/preview/LivePreviewCoverView$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}

package com.bytedance.android.livehostapi.business.depend.share;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.c_.a;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.report.ReportReason;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ShareParams {
    private ImageModel avatarLarge;
    private ImageModel avatarMedium;
    private ImageModel avatarThumb;
    private ImageModel cover;
    private String description;
    private String displayId;
    private a douPlusEntry;
    private boolean enablePromotion;
    private boolean hideDim;
    private String imageUrl;
    private boolean isAnchor;
    private boolean launchOnly;
    private LiveWebShareParams liveWebShareParams;
    private String localPath;
    private String logV3ActionType;
    private Map<String, String> logV3Params;
    private String mReportObjectId;
    private String mReportOwnerId;
    private String ownerEncryptedIdStr;
    private String ownerId;
    private String ownerIdStr;
    private String ownerName;
    private String ownerSecUid;
    private String platform;
    private List<ReportReason> reasonList;
    private String requestId;
    private Room room;
    private long roomId;
    private String roomMemberCountStr;
    private String roomTitle;
    private IShareDialogListener shareDialogListener;
    private ShareScene shareScene;
    private long shortId;
    private boolean showVipIM;
    private boolean showVipIMRedDot;
    private String title;
    private String url;
    private String userId;
    private String vid;
    private String vipIMUri;

    private ShareParams(Builder builder) {
        this.platform = builder.platform;
        this.title = builder.title;
        this.description = builder.description;
        this.imageUrl = builder.imageUrl;
        this.url = builder.url;
        this.localPath = builder.localPath;
        this.roomId = builder.roomId;
        this.ownerId = builder.ownerId;
        this.userId = builder.userId;
        this.ownerIdStr = builder.ownerIdStr;
        this.shortId = builder.shortId;
        this.avatarThumb = builder.avatarThumb;
        this.avatarMedium = builder.avatarMedium;
        this.avatarLarge = builder.avatarLarge;
        this.cover = builder.cover;
        this.ownerName = builder.ownerName;
        this.isAnchor = builder.isAnchor;
        this.requestId = builder.requestId;
        this.logV3ActionType = builder.logV3ActionType;
        this.reasonList = builder.reasonList;
        this.room = builder.room;
        this.logV3Params = builder.logV3Params;
        this.displayId = builder.displayId;
        this.vid = builder.vid;
        this.mReportObjectId = builder.mReportObjectId;
        this.mReportOwnerId = builder.mReportOwnerId;
        this.ownerEncryptedIdStr = builder.ownerEncryptedIdStr;
        this.douPlusEntry = builder.douPlusEntry;
        this.ownerSecUid = builder.ownerSecUid;
        this.launchOnly = builder.launchOnly;
        this.roomMemberCountStr = builder.roomMemberCountStr;
        this.enablePromotion = builder.enablePromotion;
        this.shareScene = builder.shareScene;
        this.showVipIM = builder.showVipIM;
        this.vipIMUri = builder.vipIMUri;
        this.showVipIMRedDot = builder.showVipIMRedDot;
        this.liveWebShareParams = builder.liveWebShareParams;
        this.shareDialogListener = builder.shareDialogListener;
        this.hideDim = builder.hideDim;
        this.roomTitle = builder.roomTitle;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Builder buildUponRoom(Room room) {
        return new Builder(room);
    }

    public static Builder buildUponUser(User user) {
        return new Builder(user);
    }

    public static Builder buildUponParams(String str, String str2) {
        return new Builder(str, str2);
    }

    public static Builder buildShareScene(ShareScene shareScene) {
        return new Builder(shareScene);
    }

    public static Builder buildUponLocalPath(String str) {
        return new Builder(str);
    }

    public String getTitle() {
        return this.title;
    }

    public String getRoomTitle() {
        return this.roomTitle;
    }

    public String getDescription() {
        return this.description;
    }

    public String getUrl() {
        return this.url;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getOwnerIdStr() {
        return this.ownerIdStr;
    }

    public long getShortId() {
        return this.shortId;
    }

    public List<ReportReason> getReasonList() {
        return this.reasonList;
    }

    public ImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public ImageModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public ImageModel getAvatarLarge() {
        return this.avatarLarge;
    }

    public ImageModel getCover() {
        return this.cover;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public boolean isAnchor() {
        return this.isAnchor;
    }

    public String getLogV3ActionType() {
        return this.logV3ActionType;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public Room getRoom() {
        return this.room;
    }

    public String getRoomMemberCountStr() {
        return this.roomMemberCountStr;
    }

    public Map<String, String> getLogV3Params() {
        return this.logV3Params;
    }

    public String getDisplayId() {
        return this.displayId;
    }

    public String getReportObjectId() {
        return this.mReportObjectId;
    }

    public String getReportOwnerId() {
        return this.mReportOwnerId;
    }

    public void setDisplayId(String str) {
        this.displayId = str;
    }

    public String getVid() {
        return this.vid;
    }

    public String getOwnerEncryptedIdStr() {
        return this.ownerEncryptedIdStr;
    }

    public void setOwnerEncryptedIdStr(String str) {
        this.ownerEncryptedIdStr = str;
    }

    public a getDouPlusEntry() {
        a aVar = this.douPlusEntry;
        return aVar == null ? a.a() : aVar;
    }

    public String getOwnerSecUid() {
        return this.ownerSecUid;
    }

    public boolean isLaunchOnly() {
        return this.launchOnly;
    }

    public boolean isEnablePromotion() {
        return this.enablePromotion;
    }

    public ShareScene getShareScene() {
        return this.shareScene;
    }

    public boolean getShowVipIM() {
        return this.showVipIM;
    }

    public String getVipIMUri() {
        return this.vipIMUri;
    }

    public boolean getShowVipIMRedDot() {
        return this.showVipIMRedDot;
    }

    public LiveWebShareParams getLiveWebShareParams() {
        return this.liveWebShareParams;
    }

    public IShareDialogListener getShareDialogListener() {
        return this.shareDialogListener;
    }

    public boolean isHideDim() {
        return this.hideDim;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Builder {
        private ImageModel avatarLarge;
        private ImageModel avatarMedium;
        private ImageModel avatarThumb;
        private ImageModel cover;
        private String description;
        private String displayId;
        private a douPlusEntry;
        private boolean enablePromotion;
        private boolean hideDim;
        private String imageUrl;
        private boolean isAnchor;
        private boolean launchOnly;
        private LiveWebShareParams liveWebShareParams;
        private String localPath;
        private String logV3ActionType;
        private Map<String, String> logV3Params;
        private String mReportObjectId;
        private String mReportOwnerId;
        private String ownerEncryptedIdStr;
        private String ownerId;
        private String ownerIdStr;
        private String ownerName;
        private String ownerSecUid;
        private String platform;
        private List<ReportReason> reasonList;
        private String requestId;
        private Room room;
        private long roomId;
        private String roomMemberCountStr;
        private String roomTitle;
        private IShareDialogListener shareDialogListener;
        private ShareScene shareScene;
        private long shortId;
        private boolean showVipIM;
        private boolean showVipIMRedDot;
        private String title;
        private String url;
        private String userId;
        private String vid;
        private String vipIMUri;

        private Builder() {
            this.url = "";
            this.title = "";
            this.roomTitle = "";
            this.description = "";
            this.imageUrl = "";
            this.localPath = "";
        }

        private Builder(Room room) {
            this.url = "";
            this.title = "";
            this.roomTitle = "";
            this.description = "";
            this.imageUrl = "";
            this.localPath = "";
            this.roomId = room.getId();
            this.cover = room.getCover();
            this.requestId = room.getRequestId();
            this.url = room.getShareUrl();
            this.title = room.getTitle();
            this.room = room;
            this.roomTitle = room.getTitle();
            User owner = room.getOwner();
            if (owner != null) {
                this.ownerId = owner.getId();
                this.ownerIdStr = owner.getIdStr();
                this.ownerEncryptedIdStr = owner.getEncryptedId();
                this.shortId = owner.getShortId();
                this.displayId = owner.getDisplayId();
                this.avatarThumb = owner.getAvatarThumb();
                this.avatarMedium = owner.getAvatarMedium();
                this.avatarLarge = owner.getAvatarLarge();
                this.ownerName = owner.getNickName();
                this.displayId = owner.displayId;
                this.ownerSecUid = owner.getId();
            }
        }

        private Builder(User user) {
            this.url = "";
            this.title = "";
            this.roomTitle = "";
            this.description = "";
            this.imageUrl = "";
            this.localPath = "";
            if (user != null) {
                this.ownerId = user.getId();
                this.ownerIdStr = user.getIdStr();
                this.ownerEncryptedIdStr = user.getEncryptedId();
                this.shortId = user.getShortId();
                this.displayId = user.getDisplayId();
                this.avatarThumb = user.getAvatarThumb();
                this.avatarMedium = user.getAvatarMedium();
                this.avatarLarge = user.getAvatarLarge();
                this.ownerName = user.getNickName();
                this.displayId = user.displayId;
                this.ownerSecUid = user.getId();
            }
        }

        private Builder(String str, String str2) {
            this.url = "";
            this.title = "";
            this.roomTitle = "";
            this.description = "";
            this.imageUrl = "";
            this.localPath = "";
            this.mReportObjectId = str;
            this.mReportOwnerId = str2;
        }

        private Builder(String str) {
            this.url = "";
            this.title = "";
            this.roomTitle = "";
            this.description = "";
            this.imageUrl = "";
            this.localPath = "";
            this.localPath = str;
        }

        private Builder(ShareScene shareScene) {
            this.url = "";
            this.title = "";
            this.roomTitle = "";
            this.description = "";
            this.imageUrl = "";
            this.localPath = "";
            this.shareScene = shareScene;
        }

        public void setShareScene(ShareScene shareScene) {
            this.shareScene = shareScene;
        }

        public void setRoomId(long j) {
            this.roomId = j;
        }

        public Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder setEnablePromotion(boolean z) {
            this.enablePromotion = z;
            return this;
        }

        public Builder setDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder setImageUrl(String str) {
            this.imageUrl = str;
            return this;
        }

        public Builder setUrl(String str) {
            this.url = str;
            return this;
        }

        public Builder setUrl(String str, Map<String, String> map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            UrlBuilder urlBuilder = new UrlBuilder(str);
            if (map2 != null) {
                Iterator it = map2.keySet().iterator();
                while (it.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    urlBuilder.addParam(str2, (String) ZeusTransformUtils.preCheckCast(map2.get(str2), String.class, "com.byted.broadcast.lite"));
                }
            }
            this.url = urlBuilder.build();
            return this;
        }

        public Builder setLocalFilePath(String str) {
            this.localPath = str;
            return this;
        }

        public Builder setAnchor(boolean z) {
            this.isAnchor = z;
            return this;
        }

        public Builder setLogV3ActionType(String str) {
            this.logV3ActionType = str;
            return this;
        }

        public Builder setPlatform(String str) {
            this.platform = str;
            return this;
        }

        public Builder setReason(List<ReportReason> list) {
            this.reasonList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            return this;
        }

        public Builder setRoom(Room room) {
            this.room = room;
            return this;
        }

        public Builder setUserId(String str) {
            this.userId = str;
            return this;
        }

        public Builder setLogV3Params(Map<String, String> map) {
            this.logV3Params = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            return this;
        }

        public Builder setDouPlusEntry(a aVar) {
            this.douPlusEntry = aVar;
            return this;
        }

        public Builder setVid(String str) {
            this.vid = str;
            return this;
        }

        public Builder setOwenerSecUid(String str) {
            this.ownerSecUid = str;
            return this;
        }

        public Builder setRoomMemberCountStr(String str) {
            this.roomMemberCountStr = str;
            return this;
        }

        public void setReportObjectId(String str) {
            this.mReportObjectId = str;
        }

        public void setReportOwnerId(String str) {
            this.mReportOwnerId = str;
        }

        public ShareParams build() {
            return new ShareParams(this);
        }

        public String getRequestId() {
            return this.requestId;
        }

        public void setRequestId(String str) {
            this.requestId = str;
        }

        public Builder setLaunchOnly() {
            this.launchOnly = true;
            return this;
        }

        public Builder setShowVipIM(boolean z) {
            this.showVipIM = z;
            return this;
        }

        public Builder setVipIMUri(String str) {
            this.vipIMUri = str;
            return this;
        }

        public Builder setShowVipIMRedDot(boolean z) {
            this.showVipIMRedDot = z;
            return this;
        }

        public Builder setLiveWebShareParams(LiveWebShareParams liveWebShareParams) {
            this.liveWebShareParams = liveWebShareParams;
            return this;
        }

        public LiveWebShareParams getLiveWebShareParams() {
            return this.liveWebShareParams;
        }

        public Builder setShareDialogListener(IShareDialogListener iShareDialogListener) {
            this.shareDialogListener = (IShareDialogListener) ZeusTransformUtils.wrapperContextForParams(iShareDialogListener, IShareDialogListener.class, "com.byted.broadcast.lite");
            return this;
        }

        public Builder setHideDim(boolean z) {
            this.hideDim = z;
            return this;
        }
    }
}

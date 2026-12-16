package com.bytedance.android.livesdkapi.feed;

import android.os.Bundle;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.open.OpenRoom;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ArgumentsBuilder {
    public static Bundle buildRoomArgs(OpenRoom openRoom) {
        Bundle bundle = new Bundle();
        if (openRoom != null) {
            bundle.putLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID, openRoom.getId());
            if (openRoom.getOwner() != null && openRoom.getOwner().getAvatarThumb() != null) {
                bundle.putStringArrayList(ILiveRoomPlayFragment.EXTRA_BG_URLS, new ArrayList<>(openRoom.getOwner().getAvatarThumb().getUrls()));
            }
            bundle.putString(ILiveRoomPlayFragment.EXTRA_REQUEST_ID, openRoom.getResId());
            bundle.putString(ILiveRoomPlayFragment.EXTRA_LOG_PB, openRoom.getLogPb());
            if (TTLiveService.getLiveService() != null && TTLiveService.getLiveService().roomService() != null && TTLiveService.getLiveService().roomService().getCurrentRoom() != null) {
                Room currentRoom = TTLiveService.getLiveService().roomService().getCurrentRoom();
                if (currentRoom != null) {
                    bundle.putString(ILiveRoomPlayFragment.EXTRA_USER_FROM, String.valueOf(currentRoom.getUserFrom()));
                }
                if (currentRoom != null) {
                    bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_IS_THIRD_PARTY, currentRoom.isThirdParty);
                }
            }
            bundle.putSerializable(ILiveRoomPlayFragment.EXTRA_STREAM_URL, openRoom.getStreamUrl());
        }
        return bundle;
    }

    public static Bundle buildRoomArgs(Room room) {
        Bundle bundle = new Bundle();
        if (room != null) {
            bundle.putLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID, room.getId());
            if (room.getOwner() != null && room.getOwner().getAvatarThumb() != null) {
                bundle.putStringArrayList(ILiveRoomPlayFragment.EXTRA_BG_URLS, new ArrayList<>(room.getOwner().getAvatarThumb().getUrls()));
            }
            bundle.putString(ILiveRoomPlayFragment.EXTRA_REQUEST_ID, room.getRequestId());
            bundle.putString(ILiveRoomPlayFragment.EXTRA_LOG_PB, room.getLog_pb());
            bundle.putString(ILiveRoomPlayFragment.EXTRA_SOURCE_TYPE, room.getSourceType());
            if (TTLiveService.getLiveService() != null && TTLiveService.getLiveService().roomService() != null && TTLiveService.getLiveService().roomService().getCurrentRoom() != null) {
                Room currentRoom = TTLiveService.getLiveService().roomService().getCurrentRoom();
                bundle.putString(ILiveRoomPlayFragment.EXTRA_USER_FROM, String.valueOf(currentRoom.getUserFrom()));
                bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_IS_THIRD_PARTY, currentRoom.isThirdParty);
            }
            bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_STREAM_URL, room.buildPullUrl());
            bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_SDK_PARAMS, room.getSdkParams());
            bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_STREAM_DATA, room.getMultiStreamData());
            bundle.putSerializable(ILiveRoomPlayFragment.EXTRA_STREAM_URL, room.getStreamUrl());
            bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_DEFAULT_RESOLUTION, room.getMultiStreamDefaultQualitySdkKey());
            bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_LIVE_IS_SCREEN_SHOT, room.isScreenshot);
            bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_LIVE_IS_THIRD_PARTY, room.isThirdParty);
            StreamUrlExtra.SrConfig srConfig = room.getStreamUrlExtraSafely().getSrConfig();
            if (srConfig != null) {
                bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_STREAM_SR_ENABLED, srConfig.enabled);
                bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_STREAM_SR_ANTI_ALIAS, srConfig.antiAlias);
                bundle.putInt(ILiveRoomPlayFragment.EXTRA_STREAM_SR_STRENGTH, srConfig.strength);
            }
            bundle.putInt(ILiveRoomPlayFragment.EXTRA_STREAM_TYPE, room.getStreamType().ordinal());
            bundle.putString("anchor_id", room.getOwnerUserId());
            bundle.putLong(ILiveRoomPlayFragment.EXTRA_APP_ID, room.appId);
            bundle.putLong(ILiveRoomPlayFragment.EXTRA_XIGUA_UID, room.extra == null ? 0L : room.extra.xiguaUid);
            bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_IS_MEDIA, room.roomLayout == 1);
        }
        return bundle;
    }

    public static Bundle buildRoomArgs(Bundle bundle, Room room) {
        if (bundle != null && room != null) {
            bundle.putLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID, room.getId());
            if (room.getOwner() != null && room.getOwner().getAvatarThumb() != null) {
                bundle.putStringArrayList(ILiveRoomPlayFragment.EXTRA_BG_URLS, new ArrayList<>(room.getOwner().getAvatarThumb().getUrls()));
                bundle.putParcelable(ILiveRoomPlayFragment.EXTRA_PRE_AVATAR_THUMB, room.getOwner().getAvatarThumb());
            }
            bundle.putString(ILiveRoomPlayFragment.EXTRA_REQUEST_ID, room.getRequestId());
            bundle.putString(ILiveRoomPlayFragment.EXTRA_LOG_PB, room.getLog_pb());
            bundle.putString(ILiveRoomPlayFragment.EXTRA_SOURCE_TYPE, room.getSourceType());
            if (TTLiveService.getLiveService() != null && TTLiveService.getLiveService().roomService() != null && TTLiveService.getLiveService().roomService().getCurrentRoom() != null) {
                Room currentRoom = TTLiveService.getLiveService().roomService().getCurrentRoom();
                bundle.putString(ILiveRoomPlayFragment.EXTRA_USER_FROM, String.valueOf(currentRoom.getUserFrom()));
                bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_IS_THIRD_PARTY, currentRoom.isThirdParty);
            }
            if (!room.hasMicRoomField()) {
                bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_STREAM_URL, room.buildPullUrl());
                bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_SDK_PARAMS, room.getSdkParams());
                bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_STREAM_DATA, room.getMultiStreamData());
                bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_DEFAULT_RESOLUTION, room.getMultiStreamDefaultQualitySdkKey());
                bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_LIVE_IS_SCREEN_SHOT, room.isScreenshot);
                bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_LIVE_IS_THIRD_PARTY, room.isThirdParty);
                StreamUrlExtra.SrConfig srConfig = room.getStreamUrlExtraSafely().getSrConfig();
                if (srConfig != null) {
                    bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_STREAM_SR_ENABLED, srConfig.enabled);
                    bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_STREAM_SR_ANTI_ALIAS, srConfig.antiAlias);
                    bundle.putInt(ILiveRoomPlayFragment.EXTRA_STREAM_SR_STRENGTH, srConfig.strength);
                }
            }
            bundle.putInt(ILiveRoomPlayFragment.EXTRA_STREAM_TYPE, room.getStreamType().ordinal());
            bundle.putString("anchor_id", room.getOwnerUserId());
            bundle.remove(ILiveRoomPlayFragment.EXTRA_MORE_BUNDLE);
        }
        return bundle;
    }

    public static Bundle buildRoomArgs(h hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Bundle bundle = new Bundle();
        if (hVar2 != null) {
            bundle.putLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID, hVar2.getLiveRoomId());
            bundle.putString(ILiveRoomPlayFragment.EXTRA_USER_ID, hVar2.getId());
            bundle.putString("anchor_id", hVar2.getId());
            if (hVar2.getAvatarThumb() != null) {
                bundle.putStringArrayList(ILiveRoomPlayFragment.EXTRA_BG_URLS, new ArrayList<>(hVar2.getAvatarThumb().getUrls()));
            }
        }
        return bundle;
    }
}

package com.yunke.helper.script.friendinfo;
public final class QiweiFriendInfoFetcher$fetchChattingTopNameAndCompany$$inlined$sortedBy$1 implements java.util.Comparator {

    public QiweiFriendInfoFetcher$fetchChattingTopNameAndCompany$$inlined$sortedBy$1()
    {
        return;
    }

    public final int compare(Object p1, Object p2)
    {
        return kotlin.comparisons.ComparisonsKt.compareValues(Integer.valueOf(((com.yunke.rpa.uni.UiObject) p1).l().top), Integer.valueOf(((com.yunke.rpa.uni.UiObject) p2).l().top));
    }
}

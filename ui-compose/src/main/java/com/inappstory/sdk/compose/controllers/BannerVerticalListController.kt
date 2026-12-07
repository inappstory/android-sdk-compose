package com.inappstory.sdk.compose.controllers

import com.inappstory.sdk.banners.BannerData

class BannerVerticalListController {
    var bannerPlaceLoaded: (
        size: Int,
        bannerData: List<BannerData?>?,
        widgetHeight: Int
    ) -> Unit = { _, _, _ -> }

    var loadError: () -> Unit = { }

    var bannerLoaded: (bannerId: Int, isCurrent: Boolean) -> Unit = { _, _ -> }

    var bannerLoadError: (bannerId: Int, isCurrent: Boolean) -> Unit = { _, _ -> }

    var bannerIsHidden: (bannerData: BannerData?, widgetHeight: Int) -> Unit = { _, _ -> }

    internal var loadList: (() -> Unit) = {

    }

    internal var reloadList: (() -> Unit) = {

    }

    internal var pauseBanners: (() -> Unit) = {

    }

    internal var resumeBanners: (() -> Unit) = {

    }

    fun pause() {
        pauseBanners()
    }

    fun resume() {
        resumeBanners()
    }

    fun load() {
        loadList()
    }

    fun refresh() {
        reloadList()
    }

}
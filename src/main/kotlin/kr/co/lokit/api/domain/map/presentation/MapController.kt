package kr.co.lokit.api.domain.map.presentation

import kr.co.lokit.api.common.annotation.CurrentUser
import kr.co.lokit.api.common.annotation.CurrentUserId
import kr.co.lokit.api.domain.map.application.port.`in`.GetMapUseCase
import kr.co.lokit.api.domain.map.application.port.`in`.SearchLocationUseCase
import kr.co.lokit.api.domain.map.dto.AlbumMapInfoResponse
import kr.co.lokit.api.domain.map.dto.ClusterPhotoResponse
import kr.co.lokit.api.domain.map.dto.LegacyMapMeResponse
import kr.co.lokit.api.domain.map.dto.LocationInfoResponse
import kr.co.lokit.api.domain.map.dto.MapMeResponse
import kr.co.lokit.api.domain.map.dto.MapMeV2Response
import kr.co.lokit.api.domain.map.dto.PlaceSearchResponse
import kr.co.lokit.api.domain.map.presentation.mapping.toLegacyResponse
import kr.co.lokit.api.domain.map.presentation.mapping.toResponse
import kr.co.lokit.api.domain.map.presentation.mapping.toV2Response
import kr.co.lokit.api.domain.user.domain.User
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("map")
class MapController(
    private val getMapUseCase: GetMapUseCase,
    private val searchLocationUseCase: SearchLocationUseCase,
) : MapApi {
    @Deprecated("Deprecated v1.0 API. X-API-VERSION=1.1 header를 사용하여 v1.1 API를 이용해주세요.")
    @GetMapping("me")
    override fun legacyGetMe(
        @CurrentUser user: User,
        @RequestParam longitude: Double,
        @RequestParam latitude: Double,
        @RequestParam zoom: Double,
        @RequestParam(required = false) albumId: Long?,
        @RequestParam(required = false) lastDataVersion: Long?,
    ): LegacyMapMeResponse =
        getMapUseCase
            .getMe(
                user,
                longitude,
                latitude,
                zoom,
                albumId,
                lastDataVersion,
            ).toLegacyResponse()

    @GetMapping("me", version = "1.1")
    override fun getMe(
        @CurrentUser user: User,
        @RequestParam longitude: Double,
        @RequestParam latitude: Double,
        @RequestParam zoom: Double,
        @RequestParam(required = false) albumId: Long?,
        @RequestParam(required = false) lastDataVersion: Long?,
    ): MapMeResponse =
        getMapUseCase
            .getMe(
                user,
                longitude,
                latitude,
                zoom,
                albumId,
                lastDataVersion,
            ).toResponse()

    @GetMapping("me", version = "2.0")
    override fun getMeV2(
        @CurrentUser user: User,
        @RequestParam longitude: Double,
        @RequestParam latitude: Double,
        @RequestParam zoom: Double,
        @RequestParam(required = false) albumId: Long?,
    ): MapMeV2Response = getMapUseCase.getMeV2(user, longitude, latitude, zoom, albumId).toV2Response()

    @GetMapping("clusters/{clusterId}/photos")
    override fun getClusterPhotos(
        @CurrentUserId userId: Long,
        @PathVariable clusterId: String,
        @RequestParam(required = false) albumId: Long?,
    ): List<ClusterPhotoResponse> = getMapUseCase.getClusterPhotos(clusterId, userId, albumId).toResponse()

    @GetMapping("albums/{albumId}")
    @PreAuthorize("@permissionService.canAccessAlbum(#userId, #albumId)")
    override fun getAlbumMapInfo(
        @CurrentUserId userId: Long,
        @PathVariable albumId: Long,
    ): AlbumMapInfoResponse = getMapUseCase.getAlbumMapInfo(albumId).toResponse()

    @GetMapping("location")
    override fun getLocationInfo(
        @RequestParam longitude: Double,
        @RequestParam latitude: Double,
    ): LocationInfoResponse = searchLocationUseCase.getLocationInfo(longitude, latitude).toResponse()

    @GetMapping("places/search")
    override fun searchPlaces(
        @RequestParam query: String,
    ): PlaceSearchResponse = searchLocationUseCase.searchPlaces(query).toResponse()
}

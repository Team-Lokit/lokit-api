package kr.co.lokit.api.domain.map.application.port.`in`

import kr.co.lokit.api.domain.map.domain.AlbumMapInfoReadModel
import kr.co.lokit.api.domain.map.domain.ClusterPhotos
import kr.co.lokit.api.domain.map.domain.MapMeReadModel
import kr.co.lokit.api.domain.user.domain.User

interface GetMapUseCase {
    fun getMe(
        user: User,
        longitude: Double,
        latitude: Double,
        zoom: Double,
        albumId: Long? = null,
        lastDataVersion: Long? = null,
    ): MapMeReadModel

    fun getMeV2(
        user: User,
        longitude: Double,
        latitude: Double,
        zoom: Double,
        albumId: Long? = null,
    ): MapMeReadModel

    fun getClusterPhotos(
        clusterId: String,
        userId: Long?,
        albumId: Long? = null,
    ): ClusterPhotos

    fun getAlbumMapInfo(albumId: Long): AlbumMapInfoReadModel
}

package com.simonmatthias.swellyfee.data.model

import com.google.firebase.Timestamp
import java.util.*


class DataSource {

    companion object{
        fun createDeliveryDataSet() = listOf<DeliveryAd>(
            DeliveryAd(
                id = "aXTpwIieqi8Q2blf91xGniCzqh6X",
                authorId = "eqi8QniCzqh6pwIibaXTf91xGlX2",
                authorName = "Tim Saumon",
                title = "Colis alimentaire Urgent",
                description = "J'ai besoin d'envoyer rapidement ce colis avant la fin du mois",
                packageDimens = PackageDimens(weight = 10, length = 30.0, width = 30.0, height = 20.0),
                photos  = listOf("https://firebasestorage.googleapis.com/v0/b/swellyfee.appspot.com/o/colis1.png?alt=media&token=029d9747-58fa-4a66-8b84-0de18bf75994"),
                isFavorite = true,
                favoriteCount = 1,
                publishDate = Timestamp.now().toDate(),
                deliveryPrice = 20.00,
                totalWeightPrice = 20.00,
                destination = CityCountry(city = "Le Bourget", country = "France", "FR") to CityCountry(city = "Daloa", country = "Côte d'Ivoire", "CI")
            ),
            DeliveryAd(
                id = "uANMylx1ZIRG3C8agLos",
                authorId = "2dGwbMpPg2NUCNbdgTInLSsNfa33",
                authorName = "Chevre-Miel",
                title = "Vêtements à envoyer",
                description = "Une dizaine de vêtements",
                packageDimens = PackageDimens(weight = 2, length = 3.0, width = 3.0, height = 2.0),
                photos  = listOf("https://firebasestorage.googleapis.com/v0/b/swellyfee.appspot.com/o/colis2.png?alt=media&token=8df6a9cb-d72d-409d-ada7-288a8501cc39"),
                isFavorite = false,
                favoriteCount = 1,
                publishDate = Timestamp.now().toDate(),
                deliveryPrice = 15.00,
                totalWeightPrice = 10.00,
                destination = CityCountry(city = "Colombes", country = "France", "FR") to CityCountry(city = "Daloa", country = "Côte d'Ivoire", "CI")
            ),
            DeliveryAd(
                id = "7XSgbXfIWnZ2LHCrov75",
                authorId = "2dGwbMpPg2NUCNbdgTInLSsNfa33",
                authorName = "Chevre-Miel",
                title = "Colis à envoyer vite",
                description = "J'ai besoin d'envoyer rapidement ce colis avant la fin du mois",
                packageDimens = PackageDimens(weight = 10, length = 30.0, width = 30.0, height = 20.0),
                photos  = listOf("https://firebasestorage.googleapis.com/v0/b/swellyfee.appspot.com/o/colis3.png?alt=media&token=67a3a7ae-244a-4ac8-9e64-57b6be05de47"),
                isFavorite = false,
                favoriteCount = 1,
                publishDate = Timestamp.now().toDate(),
                deliveryPrice = 30.00,
                totalWeightPrice = 20.00,
                destination = CityCountry(city = "Saint-Denis", country = "France", "FR") to CityCountry(city = "Daloa", country = "Côte d'Ivoire", "CI")
            )
        )

        fun createShipmentDataSet() = listOf<ShipmentAd>(
            ShipmentAd(
                id = "XYVY8K4Vq4N1vcMvFfDi",
                authorId = "eqi8QniCzqh6pwIibaXTf91xGlX2",
                authorName = "Tim Saumon",
                description = "livraison rapide et efficace !",
                maxWeight = 10,
                isFavorite = true,
                favoriteCount = 1,
                publishDate = Timestamp.now().toDate(),
                flightDate = GregorianCalendar(2021 , Calendar.APRIL, 26).time,
                destination = CityCountry(city = "Paris", country = "France", "FR") to CityCountry(city = "Daloa", country = "Côte d'Ivoire", "CI")
            ),
            ShipmentAd(
                id = "eYPCUrgTzYHqg15MYfrS",
                authorId = "eqi8QniCzqh6pwIibaXTf91xGlX2",
                authorName = "Tim Saumon",
                description = "livraison rapide et efficace !",
                maxWeight = 10,
                isFavorite = true,
                favoriteCount = 1,
                publishDate = Timestamp.now().toDate(),
                flightDate = GregorianCalendar(2021 , Calendar.APRIL, 28).time,
                destination = CityCountry(city = "Daloa", country = "Côte d'Ivoire", "CI") to CityCountry(city = "Paris", country = "France", "FR")
        ),
            ShipmentAd(
                id = "r9LzA8oOenX54vcTwDMI",
                authorId = "2dGwbMpPg2NUCNbdgTInLSsNfa33",
                authorName = "Chevre-Miel",
                description = "J'aime voyager et pourquoi pas gagner un peu d'argent en le faisant",
                maxWeight = 10,
                isFavorite = true,
                favoriteCount = 1,
                publishDate = Timestamp.now().toDate(),
                flightDate = GregorianCalendar(2021 , Calendar.APRIL, 29).time,
                destination =  CityCountry(city = "Daloa", country = "Côte d'Ivoire", "CI") to CityCountry(city = "Ivry-sur-Seine", country = "France", "FR")
            ),
        )
    }
}
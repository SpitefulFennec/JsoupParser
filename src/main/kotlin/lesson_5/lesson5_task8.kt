package org.example.lesson_5

import org.jsoup.Jsoup
import org.jsoup.nodes.Document

fun main() {

    val doc: Document = Jsoup.connect("https://mybook.ru/author/duglas-adams/avtostopom-po-galaktike-restoran-u-konca-vselennoj/citations/").get()

    val allQuotes = doc.select(".sc-2aegk7-2")

    for (quote in allQuotes) {
        println(quote.text())
    }

}
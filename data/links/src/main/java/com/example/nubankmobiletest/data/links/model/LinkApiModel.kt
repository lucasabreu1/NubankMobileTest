package com.example.nubankmobiletest.data.links.model

import com.example.nubankmobiletest.domain.links.model.LinkModel

data class LinkApiModel(
    val alias: String,
    val _links: LinkApiModelLinks,
)

data class LinkApiModelLinks(
    val self: String,
    val short: String,
)

fun LinkApiModel.ToLinkModel(): LinkModel{

    return LinkModel(
        this._links.self,
        this._links.short,
        this.alias
    )
}
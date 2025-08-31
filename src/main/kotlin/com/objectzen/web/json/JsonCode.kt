package com.objectzen.web.json

import org.json.simple.JSONAware

class JsonCode(val code: String) : JSONAware {
    override fun toJSONString(): String {
        return code
    }
}
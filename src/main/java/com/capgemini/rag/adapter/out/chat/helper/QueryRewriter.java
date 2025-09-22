package com.capgemini.rag.adapter.out.chat.helper;

import java.util.List;

public interface QueryRewriter {
    List<String> rewrite(String query);
}

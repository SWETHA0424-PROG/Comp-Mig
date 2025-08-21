package com.theme.xerago.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class Accordion {

    @ChildResource(name = "items")
    private List<Resource> items;

    public List<Item> getItems() {
        if (items == null) {
            return Collections.emptyList();
        }

        List<Item> accordionItems = new ArrayList<>();
        for (Resource res : items) {
            accordionItems.add(new Item(
                    res.getValueMap().get("title", String.class),
                    res.getValueMap().get("content", String.class)
            ));
        }
        return accordionItems;
    }

    public static class Item {
        private final String title;
        private final String content;

        public Item(String title, String content) {
            this.title = title;
            this.content = content;
        }

        public String getTitle() { return title; }
        public String getContent() { return content; }
    }
}

package com.theme.xerago.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class,
       defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class BadgeModel {

    @ValueMapValue
    private String label;

    @ValueMapValue
    private String variant;

    @ValueMapValue
    private String icon;

    @ValueMapValue
    private String customClass;

    public String getLabel() {
        return label != null ? label : "";
    }

    public String getVariant() {
        return variant != null ? variant : "default";
    }

    public String getIcon() {
        return icon;
    }

    public String getCustomClass() {
        return customClass != null ? customClass : "";
    }
}

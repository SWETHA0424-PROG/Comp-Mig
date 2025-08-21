package com.theme.xerago.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class,
       defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class AspectRatioModel {

    @ValueMapValue
    private Double ratio;

    @ValueMapValue
    private String imagePath;

    @ValueMapValue
    private String altText;

    @ValueMapValue
    private String customClass;

    public Double getRatio() {
        return ratio != null && ratio > 0 ? ratio : 1.777; // 16/9 default
    }

    public String getImagePath() {
        return imagePath;
    }

    public String getAltText() {
        return altText;
    }

    public String getCustomClass() {
        return customClass != null ? customClass : "";
    }
}

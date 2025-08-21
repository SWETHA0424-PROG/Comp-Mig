package com.theme.xerago.core.models;

import javax.annotation.PostConstruct;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    resourceType ="xeragotheme/components/avatar",
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class AvatarModel {

    @ValueMapValue
    private String imagePath;   // DAM path

    @ValueMapValue
    private String imageUrl;    // External URL

    @ValueMapValue
    private String altText;

    @ValueMapValue
    private String initials;

    @ValueMapValue
    private String shape;       // circle | rounded | square

    @ValueMapValue
    private String size;        // sm | md | lg | custom

    @ValueMapValue
    private Long customSize;    // pixels (for custom)

    @ValueMapValue
    private Boolean ring;

    @ValueMapValue
    private Boolean grayscale;

    @ValueMapValue
    private String customClasses;

    private String imageSrcSafe;
    private String altSafe;
    private String initialsSafe;
    private String sizeClassSafe;
    private String shapeSafe;
    private boolean ringSafe;
    private boolean graySafe;
    private String classesSafe;

    @PostConstruct
    protected void init() {
        imageSrcSafe = (imagePath != null && !imagePath.isEmpty()) ? imagePath : (imageUrl != null ? imageUrl : "");
        altSafe = altText != null ? altText : "";
        initialsSafe = initials != null ? initials : "";
        shapeSafe = (shape != null && !shape.isEmpty()) ? shape : "circle";

        String s = (size != null && !size.isEmpty()) ? size : "md";
        if ("custom".equals(s)) {
            sizeClassSafe = "custom";
        } else if ("sm".equals(s) || "md".equals(s) || "lg".equals(s)) {
            sizeClassSafe = s;
        } else {
            sizeClassSafe = "md";
        }

        ringSafe = ring != null ? ring.booleanValue() : false;
        graySafe = grayscale != null ? grayscale.booleanValue() : false;
        classesSafe = customClasses != null ? customClasses : "";
    }

    public String getImageSrc() { return imageSrcSafe; }
    public String getAltText() { return altSafe; }
    public String getInitials() { return initialsSafe; }
    public String getShape() { return shapeSafe; }
    public String getSizeClass() { return sizeClassSafe; }
    public boolean isRing() { return ringSafe; }
    public boolean isGrayscale() { return graySafe; }
    public String getCustomClasses() { return classesSafe; }
    public Long getCustomSize() { return customSize; }

    public String getCustomStyle() {
        return ("custom".equals(sizeClassSafe) && customSize != null)
            ? "width:" + customSize + "px;height:" + customSize + "px;"
            : "";
    }
}

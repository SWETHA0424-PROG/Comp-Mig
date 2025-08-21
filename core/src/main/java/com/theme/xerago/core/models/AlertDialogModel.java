package com.xerago.core.models;

import com.adobe.cq.export.json.ComponentExporter;
import com.adobe.cq.export.json.ExporterConstants;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import javax.annotation.PostConstruct;

@Model(
        adaptables = SlingHttpServletRequest.class,
        adapters = { AlertDialogModel.class, ComponentExporter.class },
        resourceType = AlertDialogModel.RESOURCE_TYPE,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class AlertDialogModel implements ComponentExporter {

    protected static final String RESOURCE_TYPE = "xerago-theme/components/alert-dialog";

    @ValueMapValue private String title;
    @ValueMapValue private String description;
    @ValueMapValue private String cancelLabel;
    @ValueMapValue private String actionLabel;
    @ValueMapValue private String actionLink;
    @ValueMapValue private boolean openOnLoad;

    private String id;

    @PostConstruct
    protected void init() {
        this.id = "alertdialog-" + System.currentTimeMillis();
    }

    public String getTitle() { return title != null ? title : "Default Title"; }
    public String getDescription() { return description != null ? description : "Default description text"; }
    public String getCancelLabel() { return cancelLabel != null ? cancelLabel : "Cancel"; }
    public String getActionLabel() { return actionLabel != null ? actionLabel : "Continue"; }
    public String getActionLink() { return actionLink != null ? actionLink : "#"; }
    public boolean isOpenOnLoad() { return openOnLoad; }
    public String getId() { return id; }

    @Override
    @JsonProperty("exporterType")
    public String getExportedType() { return RESOURCE_TYPE; }
}

package dev.rezwan.rag;

import lombok.Data;

import java.util.List;

public class Models {
    private List<Model> models;

    public List<Model> getModels() {
        return models;
    }

    public void setModels(List<Model> models) {
        this.models = models;
    }
}

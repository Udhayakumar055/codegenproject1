package com.bsit.codegeneration.dto;

public class FgActRuFilterDTO {

    private String ID_;

    private Long rev_;

    private String resourceType_;

    private String name_;

    private String owner_;

    private String query_;

    private String properties_;

    public String getID_() {
        return ID_;
    }

    public void setID_(String ID_) {
        this.ID_ = ID_;
    }

    public Long getRev_() {
        return rev_;
    }

    public void setRev_(Long rev_) {
        this.rev_ = rev_;
    }

    public String getResourceType_() {
        return resourceType_;
    }

    public void setResourceType_(String resourceType_) {
        this.resourceType_ = resourceType_;
    }

    public String getName_() {
        return name_;
    }

    public void setName_(String name_) {
        this.name_ = name_;
    }

    public String getOwner_() {
        return owner_;
    }

    public void setOwner_(String owner_) {
        this.owner_ = owner_;
    }

    public String getQuery_() {
        return query_;
    }

    public void setQuery_(String query_) {
        this.query_ = query_;
    }

    public String getProperties_() {
        return properties_;
    }

    public void setProperties_(String properties_) {
        this.properties_ = properties_;
    }

    public static class Builder {

        private FgActRuFilterDTO instance = new FgActRuFilterDTO();;

        public Builder ID_(String ID_) {
            instance.setID_(ID_);
            return this;
        }

        public Builder rev_(Long rev_) {
            instance.setRev_(rev_);
            return this;
        }

        public Builder resourceType_(String resourceType_) {
            instance.setResourceType_(resourceType_);
            return this;
        }

        public Builder name_(String name_) {
            instance.setName_(name_);
            return this;
        }

        public Builder owner_(String owner_) {
            instance.setOwner_(owner_);
            return this;
        }

        public Builder query_(String query_) {
            instance.setQuery_(query_);
            return this;
        }

        public Builder properties_(String properties_) {
            instance.setProperties_(properties_);
            return this;
        }

        public FgActRuFilterDTO build() {
            return instance;
        }
    }
}

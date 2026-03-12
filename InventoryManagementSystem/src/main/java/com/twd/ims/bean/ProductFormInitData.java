package com.twd.ims.bean;

import java.util.List;
public class ProductFormInitData {
    private List<CategoryBean> categories;
    private List<SupplierBean> suppliers;

    public ProductFormInitData(List<CategoryBean> categories, List<SupplierBean> suppliers) {
        this.categories = categories;
        this.suppliers = suppliers;
    }
    
}

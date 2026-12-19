package com.cyecize.app.constants;

public class Endpoints {

    public static final String API_PREFIX                   = "/api";

    //@formatter:off
    public static final String CATEGORIES                   = API_PREFIX + "/categories";
    public static final String CATEGORY                     = API_PREFIX + "/category/{id}";

    public static final String PROD_FE                      = "/prod/{id}";
    public static final String PRODUCTS                     = API_PREFIX + "/products";
    public static final String PRODUCT                      = API_PREFIX + "/products/{id}";
    public static final String PRODUCT_CREATE               = API_PREFIX + "/product/create";
    public static final String PRODUCT_GALLERY_ITEMS        = API_PREFIX + "/product/{id}/gallery_items";
    public static final String PRODUCT_GALLERY_ITEM         = API_PREFIX + "/product/{id}/gallery_items/{imageId}";
    public static final String PRODUCTS_SELECTIONS          = API_PREFIX + "/products/selections";
    public static final String PRODUCTS_SELECTION           = API_PREFIX + "/products/selections/{id}";

    public static final String SHOPPING_CART_SESSION        = API_PREFIX + "/shopping-cart/session";
    public static final String SHOPPING_CART                = API_PREFIX + "/shopping-cart/{session}";
    public static final String SHOPPING_CART_ITEM           = API_PREFIX + "/shopping-cart/{session}/items/{prodId}";
    public static final String SHOPPING_CART_PRICING        = API_PREFIX + "/shopping-cart/{session}/pricing";
    public static final String SHOPPING_CART_COUPON_CODE    = API_PREFIX + "/shopping-cart/{session}/coupon-code";

    public static final String ORDERS_ANON                  = API_PREFIX + "/orders-anon";
    public static final String ORDERS                       = API_PREFIX + "/orders";
    public static final String ORDER                        = API_PREFIX + "/orders/{id}";
    public static final String ORDERS_STATUS                = API_PREFIX + "/orders/status";
    public static final String ORDERS_SEARCH                = API_PREFIX + "/orders/search";

    public static final String HOME_CAROUSEL                = API_PREFIX + "/home-carousel";
    public static final String HOME_CAROUSEL_ITEM           = API_PREFIX + "/home-carousel/{id}";

    public static final String QUESTION                     = API_PREFIX + "/question";
    public static final String CONTACT_INFO                 = API_PREFIX + "/contact-info";

    public static final String SPECIFICATION_TYPES          = API_PREFIX + "/specification_types";
    public static final String SPECIFICATION_TYPE           = API_PREFIX + "/specification_types/{typeId}";
    public static final String SPECIFICATION_TYPES_SEARCH   = API_PREFIX + "/specification_types/search";
    public static final String SPECIFICATION_CATEGORY       = API_PREFIX + "/specification_types/{specTypeId}/category/{catId}";
    public static final String PRODUCT_SPECS_SEARCH         = API_PREFIX + "/product_specifications/search";
    public static final String PRODUCT_SPECIFICATION        = API_PREFIX + "/product_specifications/{id}";

    public static final String LOGIN                        = API_PREFIX + "/login";
    public static final String LOGOUT                       = API_PREFIX + "/logout";
    public static final String RECOVERY_EMAIL               = API_PREFIX + "/recovery-email";
    public static final String PASSWORD_RESET               = API_PREFIX + "/password-reset";

    public static final String USER_DETAILS                 = API_PREFIX + "/user-details";

    public static final String REGISTER                     = API_PREFIX + "/register";
    public static final String CHANGE_PASSWORD              = API_PREFIX + "/change-password";
    public static final String DELETE_ACCOUNT               = API_PREFIX + "/delete-account";

    public static final String USER_ADDRESSES               = API_PREFIX + "/user-addresses";
    public static final String USER_ADDRESS                 = API_PREFIX + "/user-addresses/{id}";

    public static final String WAREHOUSE_ITEM               = API_PREFIX + "/warehouse/items/{id}";
    public static final String WAREHOUSE_DELIVERIES         = API_PREFIX + "/warehouse/deliveries";
    public static final String WAREHOUSE_DELIVERY           = API_PREFIX + "/warehouse/deliveries/{id}";
    public static final String WAREHOUSE_REVISIONS          = API_PREFIX + "/warehouse/revisions";
    public static final String WAREHOUSE_REVISION           = API_PREFIX + "/warehouse/revisions/{id}";

    public static final String SEO_SITEMAP                  = "/seo/sitemap.xml";

    public static final String PROCESS_VISITORS             = API_PREFIX + "/process-visitors";
    public static final String VISITORS_MONTH               = API_PREFIX + "/visitors/{year}/{month}";

    public static final String PROMOTIONS_SEARCH            = API_PREFIX + "/promotions/search";
    public static final String PROMOTIONS                   = API_PREFIX + "/promotions";
    public static final String PROMOTION                    = API_PREFIX + "/promotions/{id}";

    public static final String COUPON_CODES_SEARCH          = API_PREFIX + "/coupon-codes/search";
    public static final String COUPON_CODES                 = API_PREFIX + "/coupon-codes";
    public static final String COUPON_CODE                  = API_PREFIX + "/coupon-code/{code}";
    public static final String COUPON_CODE_STATISTICS       = API_PREFIX + "/coupon-code/{code}/statistics";
}

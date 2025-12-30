//package specs;
//
//
//
//import io.restassured.specification.RequestSpecification;
//
//import static specs.SpecConstants.*;
//
//public class SecureRequestSpecFactory {
//
//    public static RequestSpecification applyAuth(
//            RequestSpecification spec,
//            AuthHelper.AuthType authType
//    ) {
//
//        switch (authType) {
//
////            case OAUTH2:
////                spec.header(
////                        "Authorization",
////                        "Bearer " + TokenCache.getToken()
////                );
////                break;
//
//            case API_KEY:
//                spec.header("x-api-key", API_KEY);
//                break;
//
//            case BASIC:
//                spec.auth().preemptive()
//                        .basic(
//                                USERNAME,
//                                PASSWORD
//                        );
//                break;
//
//            default:
//                throw new IllegalArgumentException("Unsupported auth type");
//        }
//
//        return spec;
//    }
//}

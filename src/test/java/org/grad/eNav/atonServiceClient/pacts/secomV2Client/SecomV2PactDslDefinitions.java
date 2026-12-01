/*
 * Copyright (c) 2025 GLA Research and Development Directorate
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.grad.eNav.atonServiceClient.pacts.secomV2Client;

import au.com.dius.pact.consumer.dsl.DslPart;
import au.com.dius.pact.consumer.dsl.PactDslJsonBody;

import java.time.Instant;
import java.util.TimeZone;

import static org.grad.secomv2.core.base.SecomConstants.SECOM_DATE_TIME_FORMAT;

/**
 * The SECOM Pact DSL Definitions class.
 * <p/>
 * This class is a utility that contains all the consumer contract DSL
 * definitions to be used for publishing to the pacts broker.
 *
 * @author Nikolaos Vastardis (email: Nikolaos.Vastardis@gla-rad.org)
 */
public class SecomV2PactDslDefinitions {

    /**
     * SECOM Ping Response Pact Body
     */
    static final DslPart pingResponseDsl = new PactDslJsonBody()
            .datetime("timestamp", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .asBody();

    /**
     * SECOM Capability Response Pact Body
     */
    static final DslPart capabilityResponseDsl = new PactDslJsonBody()
            .array("capability")
                .object()
                    .integerMatching("containerType", "[0|1|2]", 1)
                    .stringMatcher("dataProductType", "S-(?:[1|2|4])?[\\d][\\d]|(RTZ)|(EPC)|(ASM)", "S-125")
                    .stringType("productSchemaUrl", "https://rnavlab.gla-rad.org/enav/aton-service/xsd/S125.xsd")
                    .object("implementedInterfaces", new PactDslJsonBody()
                            .booleanType("upload",  true)
                            .booleanType("uploadLink",  true)
                            .booleanType("acknowledgement",  true)
                            .booleanType("accessNotification",  true)
                            .booleanType("get", true)
                            .booleanType("getByLink", true)
                            .booleanType("getSummary", true)
                            .booleanType("subscription", true)
                            .booleanType("removeSubscription", true)
                            .booleanType("subscriptionNotification", true)
                            .booleanType("access", true)
                            .booleanType("encryptionKey", true)
                            .booleanType("publicKey", true)
                    )
                    .stringType("serviceVersion", "0.0.1")
                .closeObject()
            .closeArray()
            .asBody();

    /**
     * SECOM GetSummaryFilter Object
     */
    static final DslPart getSummaryFilterObjectDsl = new PactDslJsonBody()
            .object("envelope")
                .array("envelopeSignatureCertificate")
                .stringMatcher("^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==")
                    .closeArray().asBody()
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature",  "^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==");

    /**
     * SECOM GetSummaryFilter Object with criteria
     */
    static final DslPart getSummaryFilterObjectWithCriteriaDsl = new PactDslJsonBody()
            .object("envelope")
                .integerMatching("containerType", "^[0-2]", 0)
                .stringValue("unlocode", "GBHRW")
                .array("envelopeSignatureCertificate")
                    .stringMatcher("^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==")
                .closeArray().asBody()
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature",  "^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==");

    /**
     * SECOM GetSummaryFilter Object with Invalid ContainerType
     */
    static final DslPart getSummaryFilterObjectInvalidContainerTypeDsl = new PactDslJsonBody()
            .object("envelope")
                .integerMatching("containerType", "^[^0-2]", 5)
                .stringMatcher("dataProductType", "S-(?:[1|2|4])?[\\d][\\d]|(RTZ)|(EPC)|(ASM)", "S-125")
                .array("envelopeSignatureCertificate")
                    .stringMatcher("^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==")
                .closeArray().asBody()
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature",  "^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==");

    /**
     * SECOM GetSummaryFilter Object with invalid page number
     */
    static final DslPart getSummaryFilterObjectWithInvalidPageNumberDsl = new PactDslJsonBody()
            .object("envelope")
                .stringMatcher("dataProductType", "S-(?:[1|2|4])?[\\d][\\d]|(RTZ)|(EPC)|(ASM)", "S-125")
                .integerMatching("page", "^-[1-9][0-9]*$", -1)
                .array("envelopeSignatureCertificate")
                    .stringMatcher("^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==")
                .closeArray().asBody()
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature",  "^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==");

    /**
     * SECOM GetSummary Response Pact Body
     */
     static final DslPart getSummaryResponseDsl = new PactDslJsonBody()
            .array("summaryObject")
                .object()
                    .stringMatcher("dataReference",  "[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}", "7f000101-8ad6-1ee7-818a-d7332b920002")
                    .booleanType("dataProtection",  true)
                    .booleanType("dataCompression", true)
                    .integerMatching("containerType", "[0|1|2]", 1)
                    .stringMatcher("dataProductType", "S-(?:[1|2|4])?[\\d][\\d]|(RTZ)|(EPC)|(ASM)", "S-125")
                    .stringType("info_identifier", "test")
                    .stringType("info_name", "test")
                    .stringType("info_status", "present")
                    .stringType("info_description", "test")
                    .datetime("info_lastModifiedDate", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
                    .stringType("info_productVersion", "0.0.1")
                    .integerType("info_size", 12345)
                .closeObject()
            .closeArray()
            .asBody()
            .object("pagination")
                .integerType("totalItems", 1)
                .integerType("maxItemsPerPage", 1000)
            .closeObject()
            .asBody();

    /**
     * SECOM GetSummary Response Error Pact Body
     */
    static final DslPart getSummaryResponseErrorDsl = new PactDslJsonBody();

    /**
     * SECOM GetFilter Object
     */
    static final DslPart getFilterObjectDsl = new PactDslJsonBody()
            .object("envelope")
                .array("envelopeSignatureCertificate")
                .stringMatcher("^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==")
                    .closeArray().asBody()
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature",  "^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==");

    /**
     * SECOM GetFilter Object with valid criteria
     */
    static final DslPart getFilterObjectWithCriteriaDsl = new PactDslJsonBody()
            .object("envelope")
                .integerMatching("containerType", "^[0-2]", 0)
                .array("envelopeSignatureCertificate")
                    .stringMatcher("^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==")
                .closeArray().asBody()
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature",  "^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==");

    /**
     * SECOM GetFilter Object with invalid containerType
     */
    static final DslPart getFilterObjectWithInvalidContainerTypeDsl = new PactDslJsonBody()
            .object("envelope")
            .integerMatching("containerType", "^[^0-2]", 5)
                .stringMatcher("dataProductType", "S-(?:[1|2|4])?[\\d][\\d]|(RTZ)|(EPC)|(ASM)", "S-125")
                .array("envelopeSignatureCertificate")
                    .stringMatcher("^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==")
                .closeArray().asBody()
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature",  "^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==");

    /**
     * SECOM GetFilter Object with invalid containerType
     */
    static final DslPart getFilterObjectWithInvalidPageNumberDsl = new PactDslJsonBody()
            .object("envelope")
                .stringMatcher("dataProductType", "S-(?:[1|2|4])?[\\d][\\d]|(RTZ)|(EPC)|(ASM)", "S-125")
                .integerMatching("page", "^-[1-9][0-9]*$", -1)
                .array("envelopeSignatureCertificate")
                    .stringMatcher("^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==")
                .closeArray().asBody()
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature",  "^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==");

    /**
     * SECOM Get Pact Body
     */
    static final DslPart getResponseDsl = new PactDslJsonBody()
            .array("dataResponseObject")
                .object()
                    .stringMatcher("data",  "^[-A-Za-z0-9+/]*={0,3}$", "ZXhhbXBsZW9mYmFzZTY0ZW5jb2RlZGRhdGE=")
                    .object("exchangeMetadata", new PactDslJsonBody()
                            .booleanType("dataProtection",  true)
                            .object("digitalSignatureValue", new PactDslJsonBody()
                                    .stringMatcher("publicRootCertificateThumbprint", "^[-A-Za-z0-9+/]*={0,3}$", "cHVibGljUm9vdENlcnRpZmljYXRlVGh1bWJwcmludA===")
                                    .array("publicCertificate")
                                        .stringMatcher( "^[A-Za-z0-9+/]*={0,3}$", "cHVibGljQ2Vy+dG/lmaWNhdGU=")
                                    .closeArray()
                                    .asBody()
                                    .stringMatcher("digitalSignature", "^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ=="))
                            .booleanType("compressionFlag", false))
                    .integerMatching("ackRequest", "^[0123]$", 0)
            .closeArray()
            .asBody()
            .object("pagination")
                .integerType("totalItems", 1)
                .integerType("maxItemsPerPage", 100)
            .closeObject()
            .asBody();

    /**
     * SECOM Get Response Error Pact Body
     */
    static final DslPart getResponseErrorDsl = new PactDslJsonBody();

    /**
     * SECOM Acknowledgement Object Pact Body
     */
    static final DslPart acknowledgementObjectDsl = new PactDslJsonBody()
            .object("envelope")
                .datetime("createdAt", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
                .array("envelopeCertificate")
                    .stringMatcher("^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==")
                .closeArray().asBody()
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .stringMatcher("transactionIdentifier",  "[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}", "3fa85f64-5717-4562-b3fc-2c963f66afa6")
                .integerMatching("ackType", "[1|2|3]", 1)
                .integerMatching("nackType", "[0|1|2|3|4]", 0)
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature",  "^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==");


    /**
     * SECOM Acknowledgement Object Pact Body Without Transaction Identifier
     */
    static final DslPart acknowledgementObjectWithoutTransactionIdentifierDsl = new PactDslJsonBody()
            .object("envelope")
                .datetime("createdAt", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
                .array("envelopeCertificate")
                    .stringMatcher("^[-A-Za-z0-9+/]*={0,3}$", "ZW52ZWxvcGVDZXJ0aWZpY2F0ZQ==")
                .closeArray().asBody()
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .integerMatching("ackType", "[1|2|3]", 1)
                .integerMatching("nackType", "[0|1|2|3|4]", 0)
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature",  "^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==");


    /**
     * SECOM Acknowledgement Response Object Pact Body
     */
    static final DslPart acknowledgementResponseObjectDsl = new PactDslJsonBody()
            .nullValue("SECOM_ResponseCode")
            .stringType("message",  "Acknowledgement message.");

    /**
     * SECOM Acknowledgement Response Object Error Pact Body
     */
    static final DslPart acknowledgementResponseObjectErrorDsl = new PactDslJsonBody()
            .integerMatching("SECOM_ResponseCode", "[0|1|2|3]", 0)
            .stringType("message",  "Bad Request");

    /**
     * SECOM Subscription Request Object Pact Body
     */
    static final DslPart subscriptionRequestObjectDsl = new PactDslJsonBody()
            .object("envelope")
                .integerMatching("containerType", "[0|1|2]", 1)
                .stringMatcher("dataReference",  "[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}", "7f000101-8ad6-1ee7-818a-d7332b920002")
                .stringMatcher("dataProductType", "S-(?:[1|2|4])?[\\d][\\d]|(RTZ)|(EPC)|(ASM)", "S-125")
                .stringType("productVersion", "0.0.1")
                .stringMatcher("geometry", "^([A-Z]+\\s*\\(\\(?\\s*(-?\\d+(\\.\\d+)?)\\s+-?\\d+(\\.\\d+)?(?:\\s+-?\\d+(\\.\\d+)?)?\\s*(,\\s*(-?\\d+(\\.\\d+)?)\\s+-?\\d+(\\.\\d+)?(?:\\s+-?\\d+(\\.\\d+)?)?\\s*)*\\)\\)?\\s*)+$", "POLYGON ((-180 -90, -180 90, 180 90, 180 -90, -180 -90))")
                .stringMatcher("unlocode",  "[A-Z]{5}", "GBHRW")
                .datetime("subscriptionPeriodStart", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
                .datetime("subscriptionPeriodEnd", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
                .stringMatcher("callbackEndpoint", "[(http(s)?):\\/\\/(www\\.)?a-zA-Z0-9@:%._\\+~#=]{2,256}\\.[a-z]{2,6}\\b([-a-zA-Z0-9@:%_\\+.~#?&//=]*)", "https://rnavlab.gla-rad.org")
                .booleanType("pushAll", true)
                .array("envelopeSignatureCertificate")
                    .stringMatcher("^[-A-Za-z0-9+/]*={0,3}$", "ZGlnaXRhbFNpZ25hdHVyZQ==")
                .closeArray().asBody()
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature","^[-A-Za-z0-9+/]*={0,3}$", "ZW52ZWxvcGVDZXJ0aWZpY2F0ZQ==");

    /**
     * SECOM Subscription Response Object Pact Body
     */
    static final DslPart subscriptionResponseObjectDsl = new PactDslJsonBody()
            .stringType("message", "Subscription successfully created")
            .stringMatcher("subscriptionIdentifier",  "[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}", "3fa85f64-5717-4562-b3fc-2c963f66afa6");

    /**
     * SECOM Subscription Response Error Pact Body
     */
    static final DslPart subscriptionResponseObjectErrorDsl = new PactDslJsonBody();

    /**
     * SECOM Remove Subscription Object Pact Body
     */
    static final DslPart removeSubscriptionObjectDsl = new PactDslJsonBody()
            .object("envelope")
                .stringMatcher("subscriptionIdentifier",  "[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}", "7f000101-8ad6-1ee7-818a-d7332b920002")
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature","^[-A-Za-z0-9+/]*={0,3}$", "ZW52ZWxvcGVDZXJ0aWZpY2F0ZQ==");

    /**
     * SECOM Remove Subscription Object Pact Body
     */
    static final DslPart removeSubscriptionObjectWithBadSSubscriptionIdentifierDsl = new PactDslJsonBody()
            .object("envelope")
                .stringType("subscriptionIdentifier",  "invalid")
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature","^[-A-Za-z0-9+/]*={0,3}$", "ZW52ZWxvcGVDZXJ0aWZpY2F0ZQ==");

    /**
     * SECOM Remove Subscription Object Pact Body
     */
    static final DslPart removeSubscriptionObjectInvalidSubscriptionIdentifierDsl = new PactDslJsonBody()
            .object("envelope")
                .stringType("subscriptionIdentifier",  "00000000-0000-0000-0000-000000000000")
                .stringMatcher("envelopeRootCertificateThumbprint",  "^[-A-Za-z0-9+/]*$", "714fead3e2e4f0a01051bc4e26c30a306c456ef1")
                .datetime("envelopeSignatureTime", SECOM_DATE_TIME_FORMAT + "XXX", Instant.now(), TimeZone.getDefault())
            .closeObject()
            .asBody()
            .stringMatcher("envelopeSignature","^[-A-Za-z0-9+/]*={0,3}$", "ZW52ZWxvcGVDZXJ0aWZpY2F0ZQ==");

    /**
     * SECOM Remove Subscription Response Object Pact Body
     */
    static final DslPart removeSubscriptionObjectResponseDsl = new PactDslJsonBody()
            .stringType("message", "Subscription successfully removed");

    /**
     * SECOM Remove Subscription Response Object Error Pact Body
     */
    static final DslPart removeSubscriptionResponseObjectErrorDsl = new PactDslJsonBody();

    /**
     * SECOM Remove Subscription Response Object Error Pact Body
     */
    static final DslPart removeSubscriptionResponseObjectNotFoundDsl = new PactDslJsonBody()
            .stringType("message", "Subscriber identifier not found");
}

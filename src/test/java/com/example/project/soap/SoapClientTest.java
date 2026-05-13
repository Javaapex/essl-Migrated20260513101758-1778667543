```java
package com.example.project.soap;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.MessageFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.assertThrows;
import org.mockito.Mockito;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

@SpringJUnitConfig
public class SoapClientTest {

    private SoapClient soapClient = Mockito.mock(SoapClient.class);

    @Test
    public void testCallSoap_NullFromDate_ThrowsException() {
        Assertions.assertThrows(SOAPException.class, () -> soapClient.callSoap(null, "2022-01-01"));
    }

    @Test
    public void testCallSoap_NullToDate_ThrowsException() {
        Assertions.assertThrows(SOAPException.class, () -> soapClient.callSoap("2022-01-01", null));
    }

    @Test
    public void testCallSoap_EmptyFromDate_ThrowsException() {
        Assertions.assertThrows(SOAPException.class, () -> soapClient.callSoap("", "2022-01-01"));
    }

    @Test
    public void testCallSoap_EmptyToDate_ThrowsException() {
        Assertions.assertThrows(SOAPException.class, () -> soapClient.callSoap("2022-01-01", ""));
    }

    @Test
    public void testCallSoap_ValidInput_ReturnsSOAPMessage() throws SOAPException {
        SOAPMessage soapMessage = soapClient.callSoap("2022-01-01", "2022-01-31");
        assertThat(soapMessage, is(notNullValue()));
    }

    @Test
    public void testBuildRequest_NullFrom_ThrowsException() {
        Assertions.assertThrows(SOAPException.class, () -> soapClient.buildRequest(null, "2022-01-01"));
    }

    @Test
    public void testBuildRequest_NullTo_ThrowsException() {
        Assertions.assertThrows(SOAPException.class, () -> soapClient.buildRequest("2022-01-01", null));
    }

    @Test
    public void testBuildRequest_EmptyFrom_ThrowsException() {
        Assertions.assertThrows(SOAPException.class, () -> soapClient.buildRequest("", "2022-01-01"));
    }

    @Test
    public void testBuildRequest_EmptyTo_ThrowsException() {
        Assertions.assertThrows(SOAPException.class, () -> soapClient.buildRequest("2022-01-01", ""));
    }

    @Test
    public void testBuildRequest_ValidInput_ReturnsSOAPMessage() throws SOAPException {
        SOAPMessage soapMessage = soapClient.buildRequest("2022-01-01", "2022-01-31");
        assertThat(soapMessage, is(notNullValue()));
    }
}
```
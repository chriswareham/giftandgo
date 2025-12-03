# Technical test for Gift and Go

### Overview

A Spring Boot application to process a file submitted as a POST request to a
RESTful end point. The response must contain the result of processing the file
in JSON format.

### Requirements

* Validation of the submitted file
* A feature flag should allow bypassing of the file validation
* Validation of request origin based on IP address
* Each request must be logged in a relational database

## IP address validation

Requests originating from the following regions should be blocked:

* China
* Spain
* USA

Requests originating from the following cloud hosts should be blocked:

* AWS
* GCP
* Azure

Blocked requests must return a 403 HTTP Status Code and a descriptive reason.

IP address validation will use the following web service end point:

http://ip-api.com/json/{query}

Documentation of the web service is here (https://ip-api.com/docs/api:json).

## Request logging format

* Request ID (UUID / serial)
* Request URI
* Request timestamp
* HTTP Status Code for the response
* Request IP address
* Request country code
* Request IP provider (ISP)
* Time lapsed (time in milliseconds to complete the request)

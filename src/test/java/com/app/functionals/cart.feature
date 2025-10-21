Feature:  cart api
Background: 
Given  set basrURI "https://fakestoreapi.com"

Scenario: gettest meathod
Given set basepath "/carts/1"
When set headers
|Content-Type|application/json|
And  click getsend
Then validate the statuscode 200
Then validate the response "response"
Then validate the ID "1" as "userId"
Then clickrest

Scenario: posttest meathod
Given set basepath "/carts"
When set headers
|Content-Type|application/json|
And set inputpayload "C:\Users\Vishnu\eclipse-workspace\API_Cucumber_Cart\src\test\resources\Payload\Postcart.json"
And  click postsend
Then validate the statuscode 201
Then validate the response "response"
Then validate the response matches "11" as "id"
Then clickrest

Scenario: puttest meathod
Given set basepath "/carts/1"
When set headers
|Content-Type|application/json|
And set inputpayload "C:\Users\Vishnu\eclipse-workspace\API_Cucumber_Cart\src\test\resources\Payload\Putcart.json"
And  click puttsend
Then validate the statuscode 200
Then validate the response "response"
Then validate the ID "1" as "id"
Then clickrest
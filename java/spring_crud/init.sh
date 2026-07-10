#!/bin/bash

curl https://start.spring.io/starter.tgz \
    -d dependencies=web,data-jpa,postgresql,validation \
    -d type=maven-project \
    -d language=java \
    -d bootVersion=4.1.0-M2 \
    -d javaVersion=21 \
    -d groupId=com.noh4nsen \
    -d artifactId=spring_crud \
    -d name=spring_crud \
    -d packageName=com.noh4nsen.spring_crud | tar -xzvf -
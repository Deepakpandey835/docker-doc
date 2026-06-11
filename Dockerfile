FROM eclipse-temurin:21
COPY target/demo-doc.jar /usr/app/
WORKDIR /usr/app/
LABEL authors="Deepak pandey"
EXPOSE 8080

ENTRYPOINT ["top", "-b"]
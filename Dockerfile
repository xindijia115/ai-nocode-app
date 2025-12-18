FROM openjdk:21-jre-slim

WORKDIR /work

ENV TZ=Asia/Shanghai

RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

ADD target/*.jar ai-nocode-app.jar

EXPOSE 9999

ENTRYPOINT ["java","-jar","ai-nocode-app.jar", "--spring.profiles.active=prod"]
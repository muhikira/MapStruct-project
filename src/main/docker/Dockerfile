FROM eclipse-temurin:25-jre AS builder
WORKDIR application
ADD maven/${project.build.finalName}.jar ./application.jar
RUN java -Djarmode=tools -jar application.jar extract --layers --launcher --destination extracted

FROM eclipse-temurin:25-jre
WORKDIR application

COPY    --from=builder application/extracted/dependencies/ ./
COPY    --from=builder application/extracted/spring-boot-loader/ ./
COPY    --from=builder application/extracted/snapshot-dependencies/ ./
COPY    --from=builder application/extracted/application/ ./
ENTRYPOINT ["java", "-Djava.security.egd=file:/dev/urandom", "org.springframework.boot.loader.launch.JarLauncher"]

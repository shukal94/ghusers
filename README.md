# Github Users Information Service

---
## Requirements
1. Java 21+
2. Maven 3.9.6.x

---
## Install
1. generate classic Github access token, set it to env variables (__GH_TOKEN__)
e.g. `export GH_TOKEN=ghp_1234567890abcdef`
2. run `mvn clean package`

--
## Run
run ` java -Dspring.profiles.active=dev -jar target/ghusers-<VERSION>.jar`

---
## API reference
* __GET__ */api/v1/github/users/${username}* - returns username repositories info

example
```json
[
   {
      "name":"logging-workshop",
      "ownerLogin":"shukal94",
      "branches":[
         {
            "name":"basic_logging_config",
            "latestCommitSha":"1085e0f3c2097c4949bc63c79868e891a43b4c92"
         },
         {
            "name":"feature/api",
            "latestCommitSha":"117c9052ef3003cfbc9fd182466999bd0ccee4aa"
         },
         {
            "name":"feature/api-logging",
            "latestCommitSha":"5fcd988486b0dc5f42f9be13881ddf2449c171a9"
         },
         {
            "name":"feature/db",
            "latestCommitSha":"54f324b0d0c13f533db78c083e59621c9678c728"
         },
         {
            "name":"feature/db-logging",
            "latestCommitSha":"e5fea5aebd1d650de0116e91c56002c8c71ef443"
         },
         {
            "name":"feature/sftp",
            "latestCommitSha":"aea951ebaeca16370019eae3f693fb75e809759d"
         },
         {
            "name":"feature/sftp-logging",
            "latestCommitSha":"09a02dd2fc29cbb1cc0ce0d2553e7405af559641"
         },
         {
            "name":"feature/ui",
            "latestCommitSha":"b9be8a536dde1b708e4fa6323854d0f91121f64c"
         },
         {
            "name":"initial_state",
            "latestCommitSha":"a0cf9fd0cfd7bdf35a19b44a47859ad6bceae3e9"
         },
         {
            "name":"main",
            "latestCommitSha":"4ddb24e15bbd1b6603d585645c504804c9adcbe6"
         }
      ]
   },
   {
      "name":"pwcomponents",
      "ownerLogin":"shukal94",
      "branches":[
         {
            "name":"main",
            "latestCommitSha":"ddfa9e6e477bf1b01f2a2afd72f8cfe7cb8f9d35"
         }
      ]
   },
   {
      "name":"pwtracing",
      "ownerLogin":"shukal94",
      "branches":[
         {
            "name":"feature/allure-integration",
            "latestCommitSha":"7a8c2df43e49b8d74e50d50dab7ae68d3cb6c588"
         },
         {
            "name":"gh-pages",
            "latestCommitSha":"dbf70475ab8a174f1a4044bff1ac1434edc3cc39"
         },
         {
            "name":"main",
            "latestCommitSha":"114220adc404bafd910814103d994f8363339b60"
         }
      ]
   },
   {
      "name":"spring-aka-framework",
      "ownerLogin":"shukal94",
      "branches":[
         {
            "name":"main",
            "latestCommitSha":"8a5700c1265aff770cef9e55d4fc901d71d5e6ff"
         }
      ]
   }
]
```
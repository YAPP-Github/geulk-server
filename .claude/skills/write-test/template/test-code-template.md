# 테스트 코드 골격

## 통합 테스트

```java
package com.yapp.geulk.{domain};

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import com.yapp.geulk.TestcontainersConfiguration;

@Tag("integration")
@Import(TestcontainersConfiguration.class)
@SpringBootTest
class {Target}Test {

  @Test
  void {시나리오}() {}
}
```

## Fixture

아직 Fixture가 없다. 처음 만드는 작업에서 위치와 작성법을 정하고 이 절을 채운다.

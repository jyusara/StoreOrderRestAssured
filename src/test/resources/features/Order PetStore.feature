Feature: Crear y consultar ordenes en PetStore

  @escenario1
  Scenario Outline: Crear una orden y luego consultarla
    Given que quiero crear una orden con los siguientes datos
      | id       | <id>      |
      | petId    | <petId>   |
      | quantity | <quantity>|
      | status   | <status>  |
    Then el código de respuesta es 200
    And el campo "id" no es nulo
    And el campo "status" es "<status>"
    When consulto la orden creada
    Then el código de respuesta es 200
    And el campo "id" no es nulo
    And el campo "status" es "<status>"

    Examples:
      | id       | petId | quantity | status    |
      | 12345    | 101   | 2        | placed    |
      | 12346    | 102   | 1        | approved    |

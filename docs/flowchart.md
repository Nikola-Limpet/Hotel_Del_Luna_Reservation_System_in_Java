flowchart TD
    Start([Start Program]) --> LoadData[Load Data from File]
    LoadData --> InitRooms[Initialize Room Data]
    InitRooms --> Menu{Display Menu:<br/>1. Book Room<br/>2. View Availability<br/>3. Cancel Reservation<br/>4. Search Booking<br/>5. Exit}
    
    Menu -->|Choice 1| BookRoom[Book Room]
    BookRoom --> GetGuestInfo[Get Guest Name,<br/>Room Type, Dates]
    GetGuestInfo --> ValidateDate{Valid Date<br/>Format?}
    ValidateDate -->|No| DateError[Display Error Message]
    DateError --> Menu
    ValidateDate -->|Yes| CheckAvail{Room<br/>Available?}
    CheckAvail -->|No| NoRoomMsg[Display No Room Available]
    NoRoomMsg --> Menu
    CheckAvail -->|Yes| CalcCost[Calculate Total Cost]
    CalcCost --> CreateBooking[Create Booking Object]
    CreateBooking --> UpdateRoom[Update Room Status]
    UpdateRoom --> SaveData1[Save to File]
    SaveData1 --> SuccessMsg1[Display Success Message]
    SuccessMsg1 --> Menu
    
    Menu -->|Choice 2| ViewAvail[View Availability]
    ViewAvail --> DisplayRooms[Display All Rooms<br/>and Status]
    DisplayRooms --> Menu
    
    Menu -->|Choice 3| CancelRes[Cancel Reservation]
    CancelRes --> GetBookingID[Get Booking ID or<br/>Guest Name]
    GetBookingID --> SearchDB{Booking<br/>Found?}
    SearchDB -->|No| NotFound[Display Not Found]
    NotFound --> Menu
    SearchDB -->|Yes| ConfirmCancel{Confirm<br/>Cancellation?}
    ConfirmCancel -->|No| Menu
    ConfirmCancel -->|Yes| RemoveBooking[Remove Booking]
    RemoveBooking --> FreeRoom[Mark Room Available]
    FreeRoom --> SaveData2[Save to File]
    SaveData2 --> SuccessMsg2[Display Success Message]
    SuccessMsg2 --> Menu
    
    Menu -->|Choice 4| SearchFunc[Search Booking]
    SearchFunc --> GetSearchKey[Get Search Key:<br/>Guest Name or Room Number]
    GetSearchKey --> PerformSearch[Search in Bookings List]
    PerformSearch --> DisplayResults[Display Search Results]
    DisplayResults --> Menu
    
    Menu -->|Choice 5| SaveFinal[Save All Data to File]
    SaveFinal --> End([End Program])
    
    Menu -->|Invalid| InvalidChoice[Display Invalid Choice]
    InvalidChoice --> Menu
    
    style Start fill:#90EE90
    style End fill:#FFB6C1
    style ValidateDate fill:#FFE4B5
    style CheckAvail fill:#FFE4B5
    style SearchDB fill:#FFE4B5
    style ConfirmCancel fill:#FFE4B5
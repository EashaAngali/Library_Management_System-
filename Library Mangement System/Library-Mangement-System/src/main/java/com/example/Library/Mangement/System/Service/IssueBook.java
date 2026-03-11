package com.example.Library.Mangement.System.Service;

import com.example.Library.Mangement.System.DTO.issuebookDto;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface IssueBook {

    List<issuebookDto> GetAllData();

    issuebookDto issuebook(issuebookDto issuebookdto);

    issuebookDto addReturnDate(long id, String feild, String value);


    issuebookDto GetData(long id);
}

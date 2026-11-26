from typing import  List
from enum import Enum
from dataclasses import dataclass, field
import csv 

class property(Enum):
    EMPTY = 0x00
    A_NON_ZERO = 0x01
    A_ZERO = 0x02

@dataclass
class Block:
    id: str
    value: float = 0
    description: str = ""
    properties: list[property] = field(default_factory=list)
    constrain: list[property] = field(default_factory=list)
    is_error: bool = False
    is_single: bool = False
    is_base_choice: bool = False

@dataclass
class TestFrame:
    id: str = "Frame: "
    type: str = "[STANDARD]" 
    frame: list[str] = field(default_factory=list)
    case: list[float] = field(default_factory=list)
    caseId: str = "TC_"

test_frame_filename = "QuadraticEquationSolver/lib/src/test/resources/CategoryPartitionTest_TF_Quadratic.csv"
valid_case_filename = "QuadraticEquationSolver/lib/src/test/resources/CategoryPartitionTest_VALID_TC_Quadratic.csv"
error_case_filename = "QuadraticEquationSolver/lib/src/test/resources/CategoryPartitionTest_ERROR_TC_Quadratic.csv"

valid_case_data = []
error_case_data = []
test_frame_data = []

@dataclass
class Parameter:
    name: str
    blocks: list[Block]

data = [
    Parameter("a",[
        Block("A1", 2.0, description = "a=positive", properties=property.A_NON_ZERO, is_error=False, is_single=False, is_base_choice=True),
        Block("A2", 0.0, description = "a=negative", properties=property.A_ZERO, is_error=True),
        Block("A3", -2.0, description = "a=zero", properties=property.A_NON_ZERO),
        Block("A4", 1.0e-15,description = "a=near_zero_on_point", properties=property.A_NON_ZERO, is_error=True),
        Block("A5", 1.0e-16, description = "a=near_zero_off_point", properties=property.A_NON_ZERO, is_single=True),
        Block("A6", float('NaN'), description = "a=not_a_number", properties=property.A_NON_ZERO, is_error=True)
    ]),
    Parameter("b",[
        Block("B1", 5.0, description = "b=positive", properties= property.EMPTY, constrain=[property.A_NON_ZERO], is_base_choice=True),
        Block("B2", 0.0, description = "b=zero", properties= property.EMPTY, constrain=[property.A_NON_ZERO]),
        Block("B3", -5.0, description = "b=neagtive", properties=property.EMPTY, constrain=[property.A_NON_ZERO]),
        Block("B4", 1.0e55, description = "b=extreamly_large", properties=property.EMPTY, constrain=[property.A_NON_ZERO], is_error=True),
        Block("B5", float('NaN'), description = "b=not_a_number", properties=property.EMPTY, constrain=[property.A_NON_ZERO], is_error=True)
    ]),
    Parameter("c",[
        Block("C1", 3.0, description = "c=positive", properties=property.EMPTY, constrain=[property.A_NON_ZERO], is_base_choice=True),
        Block("C2", 0.0, description = "c=zero", properties=property.EMPTY, constrain=[property.A_NON_ZERO]),
        Block("C3", -5.0, description = "c=negative", properties=property.EMPTY, constrain=[property.A_NON_ZERO]),
        Block("C4", float('NaN'), description = "c=not_a_number", properties=property.EMPTY, constrain=[property.A_NON_ZERO], is_error=True)
    ]),
]

def find_happy_path(parameters: List[Parameter]):
    base_choice = []
    test_frame = []
    test_case = []
    bc_prop = []

    for param in parameters:
        for block in param.blocks:
            if block.is_base_choice:
                base_choice.append(block)
                test_frame.append(block.id)
                test_case.append(block.value)
                bc_prop.append(block.properties)
                break
    valid_case_data.append(test_case)
    
    frame = TestFrame(
        id = "TF_ID-0",
        type="[STANDARD]",
        frame=[base_choice[0].description, base_choice[1].description, base_choice[2].description],
        case=test_case,
        caseId="TC_ID-0"
        )
    test_frame_data.append(frame)
    return [base_choice, test_frame, test_case, bc_prop]

def generate_test_frame(parameters: List[Parameter]):
    [bs, hp_tf, hp_tc, bc_prop] = find_happy_path(parameters)

    TC_ID = "#TC_ID"
    TF_ID = "#TF_ID"
    id = 1;
    # Extract all error cases
    for p_idx, param in enumerate(parameters):
        for blk in param.blocks:
            #Skip if block is already covered in happy path
            if blk.id in hp_tf:
                continue
            # Extract all error cases
            if blk.is_error:
                bs_copy = bs.copy()
                new_tf = hp_tf.copy()
                new_tc = hp_tc.copy()
                new_bc_prop = bc_prop.copy()
                new_bc_prop.remove(bs[p_idx].properties)

                # Check for constain
                if not blk.constrain or all(
                    constraint in new_bc_prop
                    for constraint in blk.constrain
                ):
                    bs_copy[p_idx] = blk
                    new_tf[p_idx] = blk.id
                    new_tc[p_idx] = blk.value
                    new_tf.insert(0, TF_ID + "-" + str(id))
                    new_tc.insert(0, TC_ID + "-" + str(id))

                    frame = TestFrame(
                            id = "TF_ID" + "-" + str(id),
                            type="[ERROR]",
                            frame=[bs_copy[0].description, bs_copy[1].description, bs_copy[2].description],
                            case=new_tc[1:],
                            caseId=("TC_ID-" + str(id))
                            )
                    test_frame_data.append(frame)
                    error_case_data.append(new_tc)
            elif blk.is_single:
                bs_copy = bs.copy()
                new_tf = hp_tf.copy()
                new_tc = hp_tc.copy()
                new_bc_prop = bc_prop.copy()
                new_bc_prop.remove(bs[p_idx].properties)

                # Check for constain
                if not blk.constrain or all(
                    constraint in new_bc_prop
                    for constraint in blk.constrain
                ):
                    bs_copy[p_idx] = blk
                    new_tf[p_idx] = blk.id
                    new_tc[p_idx] = blk.value
                    new_tf.insert(0, TF_ID + "-" + str(id))
                    new_tc.insert(0, TC_ID + "-" + str(id))
                    frame = TestFrame(
                            id = "TF_ID" + "-" + str(id),
                            type="[SINGLE]",
                            frame=[bs_copy[0].description, bs_copy[1].description, bs_copy[2].description],
                            case=new_tc[1:],
                            caseId=("TC_ID-" + str(id))
                            )
                    test_frame_data.append(frame)
                    valid_case_data.append(new_tc)
            else:
                bs_copy = bs.copy()
                new_tf = hp_tf.copy()
                new_tc = hp_tc.copy()
                new_bc_prop = bc_prop.copy()
                new_bc_prop.remove(bs[p_idx].properties)

                # Check for constain
                if not blk.constrain or all(
                    constraint in new_bc_prop
                    for constraint in blk.constrain
                ):
                    bs_copy[p_idx] = blk
                    new_tf[p_idx] = blk.id
                    new_tc[p_idx] = blk.value
                    new_tf.insert(0, TF_ID + "-" + str(id))
                    new_tc.insert(0, TC_ID + "-" + str(id))
                    frame = TestFrame(
                            id = "TF_ID" + "-" + str(id),
                            type="[STANDARD]",
                            frame=[bs_copy[0].description, bs_copy[1].description, bs_copy[2].description],
                            case=new_tc[1:],
                            caseId=("TC_ID-" + str(id))
                            )
                    test_frame_data.append(frame)
                    valid_case_data.append(new_tc)
            id = id + 1



if __name__ == "__main__":
    generate_test_frame(data)

        
headers_TF = ["#TF_ID", "a", "b", "c"]
with open(test_frame_filename, mode="w", newline="", encoding="utf-8") as file:
    for tf in test_frame_data:
        print(tf.id + " " + tf.type, file=file)
        print("    Frame: ", end ="", file=file)
        print(tf.frame, file=file)
        print("    Case: ", end ="", file=file)
        print("(a = " + str(tf.case[0]) + ", b = " +  str(tf.case[1]) + ", c = " + str(tf.case[2]) + ") ", file=file)
        print("    Test Case ID: ", tf.caseId + "\n", file=file)

headers_TC = ["#TC_ID","a", "b", "c"]
with open(error_case_filename, mode="w", newline="", encoding="utf-8") as file:
    writer = csv.writer(file)
    writer.writerow(headers_TC)
    writer.writerows(error_case_data) # Writes all dictionary rows

with open(valid_case_filename, mode="w", newline="", encoding="utf-8") as file:
    writer = csv.writer(file)
    writer.writerow(headers_TC)
    writer.writerows(valid_case_data) # Writes all dictionary rows
